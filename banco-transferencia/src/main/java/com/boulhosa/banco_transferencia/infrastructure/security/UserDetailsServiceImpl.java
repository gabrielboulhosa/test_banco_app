package com.boulhosa.banco_transferencia.infrastructure.security;

import com.boulhosa.banco_transferencia.business.dtos.UsuarioDto;
import com.boulhosa.banco_transferencia.infrastructure.Services.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl {

    @Autowired
    private UsuarioService usuarioService;


    public UserDetails carregaDadosDoUsuario(String email, String token) throws UsernameNotFoundException {

        UsuarioDto usuario = usuarioService.buscarUsuarioPorEmail(email, token);



        return org.springframework.security.core.userdetails.User
                .withUsername(usuario.getEmail()) // Define o nome de usuário como o e-mail
                .password(usuario.getSenha()) // Define a senha do usuário
                .build(); // Constrói o objeto UserDetails
    }


}
