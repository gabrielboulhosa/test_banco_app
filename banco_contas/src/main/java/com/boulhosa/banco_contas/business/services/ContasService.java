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

@Service
@RequiredArgsConstructor
public class ContasService {

    private final ContasRepository contasRepository;
    private final UsuarioClient usuarioClient;
    private final JwtUtil jwtUtil;
    private final ContaConverter contaConverter;

    public ContaDto criarConta(ContaDto contaDto, String token) {

        String email = jwtUtil.extractUsername(token.substring(7));

        UsuarioDto usuarioDto = usuarioClient.buscarUsuarioPorEmail(email, token);

        contaDto.setNome(usuarioDto.getNome());
        contaDto.setSobrenome(usuarioDto.getSobrenome());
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
}
