package com.boulhosa.banco_transferencia.infrastructure.Services;

import com.boulhosa.banco_transferencia.business.dtos.UsuarioDto;
import com.boulhosa.banco_transferencia.infrastructure.Client.UsuarioClient;
import lombok.*;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioClient usuarioClient;

    public UsuarioDto buscarUsuarioPorEmail(String email, String token) {
        return usuarioClient.buscarUsuarioPorEmail(email, token);
    }
}
