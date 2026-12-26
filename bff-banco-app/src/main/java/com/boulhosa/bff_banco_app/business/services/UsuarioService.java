package com.boulhosa.bff_banco_app.business.services;

import com.boulhosa.bff_banco_app.business.DTOS.LoginDto;
import com.boulhosa.bff_banco_app.business.DTOS.UsuarioDto;
import com.boulhosa.bff_banco_app.infrastructure.client.UsuarioClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioClient usuarioClient;
    private final ContaService contaService;


    public UsuarioDto cadastrarUsuario(UsuarioDto usuarioDto) {
        return usuarioClient.cadastrarUsuario(usuarioDto);
    }

    public String login(LoginDto loginDto) {
        return usuarioClient.login(loginDto);
    }

    public UsuarioDto buscarUsuarioPorEmail(String email, String token) {
        return usuarioClient.buscarUsuarioPorEmail(email, token);
    }

    public UsuarioDto buscarUsuarioPorCpf(String cpf, String token) {
        return usuarioClient.buscarUsuarioPorCpf(cpf, token);
    }

    public void deletarUsuarioPorEmail(String email, String token) {
        usuarioClient.deletarPorEmail(email, token);
    }

    public UsuarioDto atualizarUsuario(UsuarioDto usuarioDto, String token) {
        UsuarioDto atualizado = usuarioClient.atualizarUsuario(usuarioDto, token);
        contaService.atualizarConta(token);
        return atualizado;
    }
}
