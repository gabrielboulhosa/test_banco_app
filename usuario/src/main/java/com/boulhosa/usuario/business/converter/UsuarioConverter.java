package com.boulhosa.usuario.business.converter;

import com.boulhosa.usuario.business.DTOS.UsuarioDto;
import com.boulhosa.usuario.insfrastructure.entity.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioConverter {

    public UsuarioDto paraDto(Usuario usuario){
        return UsuarioDto.builder()
                .nome(usuario.getNome())
                .sobrenome(usuario.getSobrenome())
                .cpf(usuario.getCpf())
                .email(usuario.getEmail())
                .build();
    }

    public Usuario paraEntity(UsuarioDto usuarioDto){
        return Usuario.builder()
                .nome(usuarioDto.getNome())
                .sobrenome(usuarioDto.getSobrenome())
                .cpf(usuarioDto.getCpf())
                .email(usuarioDto.getEmail())
                .senha(usuarioDto.getSenha())
                .build();
    }
}
