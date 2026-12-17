package com.boulhosa.banco_contas.business.services;

import com.boulhosa.banco_contas.business.ContaConverter;
import com.boulhosa.banco_contas.business.dtos.ContaDto;
import com.boulhosa.banco_contas.business.dtos.UsuarioDto;
import com.boulhosa.banco_contas.infrastructure.ContasRepository;
import com.boulhosa.banco_contas.infrastructure.client.UsuarioClient;
import com.boulhosa.banco_contas.infrastructure.entity.ContasEntity;
import com.boulhosa.banco_contas.infrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;

@Service
@RequiredArgsConstructor
public class ContasService {

    private final ContasRepository contasRepository;
    private final UsuarioClient usuarioClient;
    private final JwtUtil jwtUtil;
    private final ContaConverter contaConverter;
    private final SecureRandom random = new SecureRandom();

    public ContaDto criarConta(ContaDto contaDto, String token) {

        String email = jwtUtil.extractUsername(token.substring(7));

        UsuarioDto usuarioDto = usuarioClient.buscarUsuarioPorEmail(email, token);

        contaDto.setNome(usuarioDto.getNome());
        contaDto.setSobrenome(usuarioDto.getSobrenome());
        contaDto.setNumeroConta(gerarNumeroConta());
        contaDto.setUsuarioId(usuarioDto.getId());

        if (contasRepository
                .findByUsuarioIdAndTipoContaEnum(
                        usuarioDto.getId(),
                        contaDto.getTipoContaEnum())
                .isPresent()) {
            throw new RuntimeException("Este usuário já possui uma conta desse tipo.");
        }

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

    public ContaDto buscarContaPorNumero(String numeroConta){
        return contaConverter.paraDto(contasRepository.findByNumeroConta(numeroConta)
                .orElseThrow(() -> new RuntimeException("Conta não encontrada com o número: " + numeroConta)));
    }

    public ContaDto buscarPorUsuarioId(Long usuarioId){
        return contaConverter.paraDto(contasRepository.findByUsuarioId(usuarioId)
                .orElseThrow(() -> new RuntimeException("Conta não encontrada para o usuário com ID: " + usuarioId)));
    }

    public void deletarContaPorNumero(String numeroConta){
        if (!contasRepository.existsByNumeroConta(numeroConta)) {
            throw new RuntimeException("Conta não encontrada com o número: " + numeroConta);
        }
        contasRepository.deleteByNumeroConta(numeroConta);
    }
}
