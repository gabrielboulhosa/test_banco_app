package com.boulhosa.banco_contas.business.services;

import com.boulhosa.banco_contas.business.ContaConverter;
import com.boulhosa.banco_contas.business.dtos.ContaDto;
import com.boulhosa.banco_contas.business.dtos.UsuarioDto;
import com.boulhosa.banco_contas.infrastructure.ContasRepository;
import com.boulhosa.banco_contas.infrastructure.client.UsuarioClient;
import com.boulhosa.banco_contas.infrastructure.entity.ContasEntity;
import com.boulhosa.banco_contas.infrastructure.enums.TipoContaEnum;
import com.boulhosa.banco_contas.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.security.SecureRandom;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ContasService {

    private final ContasRepository contasRepository;
    private final UsuarioClient usuarioClient;
    private final JwtUtil jwtUtil;
    private final ContaConverter contaConverter;
    private final SecureRandom random = new SecureRandom();

    public ContaDto criarConta(ContaDto contaDto, String token) {

        UsuarioDto usuarioDto = buscarUsuarioDoToken(token);

        if
        (contasRepository.existsByUsuarioIdAndTipoContaEnum(
                usuarioDto.getId(),
                contaDto.getTipoContaEnum())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Usuário já possui uma conta do tipo: " + contaDto.getTipoContaEnum());
        }

        contaDto.setNome(usuarioDto.getNome());
        contaDto.setSobrenome(usuarioDto.getSobrenome());
        contaDto.setNumeroConta(gerarNumeroConta());
        contaDto.setSaldo(100.00);
        contaDto.setUsuarioId(usuarioDto.getId());

        return contaConverter.paraDto(contasRepository.save(contaConverter.paraEntity(contaDto)));
    }

    private String gerarNumeroConta() {
       String numero;

       do
       {
           StringBuilder sb = new StringBuilder();
           for (int i = 1; i < 11; i++) {
               sb.append(random.nextInt(10));
           }

           numero = sb.toString();
       } while (contasRepository.existsByNumeroConta(numero));

       return numero;
    }

    private UsuarioDto buscarUsuarioDoToken(String token) {
        String email = jwtUtil.extractUsername(token.substring(7));
        return usuarioClient.buscarUsuarioPorEmail(email, token);
    }

    private void validarDono(Long usuarioIdDaConta, UsuarioDto usuarioDto) {
        if (!usuarioDto.getId().equals(usuarioIdDaConta)) {
            throw new ResponseStatusException(HttpStatus.FORBIDDEN, "Esta conta não pertence ao usuário.");
        }
    }

    private ContasEntity buscarContaDoUsuario(String numeroConta, String token) {
        UsuarioDto usuarioDto = buscarUsuarioDoToken(token);

        ContasEntity conta = contasRepository.findByNumeroConta(numeroConta)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Conta não encontrada com o número: " + numeroConta));

        validarDono(conta.getUsuarioId(), usuarioDto);
        return conta;
    }

    public ContaDto buscarContaPorNumero(String numeroConta, String token){
        return contaConverter.paraDto(buscarContaDoUsuario(numeroConta, token));
    }

    public List<ContaDto> buscarPorUsuarioId(Long usuarioId, String token){

        validarDono(usuarioId, buscarUsuarioDoToken(token));

        List<ContasEntity> contas =
                contasRepository.findAllByUsuarioId(usuarioId);

        if (contas.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhuma conta encontrada para o usuário com ID: " + usuarioId);
        }

        return contaConverter.paraDtoList(contas);
    }

    public void deletarContaPorNumero(String numeroConta, String token){
       ContasEntity conta = buscarContaDoUsuario(numeroConta, token);
        contasRepository.delete(conta);
    }


    public List<ContaDto> atualizarConta(String token) {

        UsuarioDto usuarioDto = buscarUsuarioDoToken(token);

        List<ContasEntity> contas = contasRepository.findAllByUsuarioId(usuarioDto.getId());

        if (contas.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Nenhuma conta encontrada para o usuário com ID: " + usuarioDto.getId());
        }

        contas.forEach(conta -> {
            conta.setNome(usuarioDto.getNome());
            conta.setSobrenome(usuarioDto.getSobrenome());
        });

        return contaConverter.paraDtoList(contasRepository.saveAll(contas));

    }

    //sacar e depositar vai ser usado no transaction service, mas por enquanto vai ficar aqui

    @Transactional
    public ContaDto sacar(String numeroConta, Double valor, String token) {

        if (valor == null || valor <= 0) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Valor do saque deve ser maior que zero.");
        }

        ContasEntity conta = buscarContaDoUsuario(numeroConta, token);

        if (conta.getSaldo() < valor) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Saldo insuficiente para o saque.");
        }

        conta.setSaldo(conta.getSaldo() - valor);
        return contaConverter.paraDto(contasRepository.save(conta));
    }

    @Transactional
    public ContaDto depositar(String numeroConta, Double valor) {

        if (valor == null || valor <= 0) {

            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Valor do depósito deve ser maior que zero.");
        }

        ContasEntity conta = contasRepository.findByNumeroConta(numeroConta)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Conta não encontrada com o número: " + numeroConta));

        conta.setSaldo(conta.getSaldo() + valor);
        return contaConverter.paraDto(contasRepository.save(conta));

    }
}
