package com.boulhosa.banco_contas.infrastructure.security;


import com.boulhosa.banco_contas.business.dtos.UsuarioDto;
import com.boulhosa.banco_contas.infrastructure.client.UsuarioClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsServiceImpl {

    // Repositório para acessar dados de usuário no banco de dados
    @Autowired
    private UsuarioClient usuarioClient;



    public UserDetails carregaDadosDoUsuario(String email, String token) {

        UsuarioDto usuario = usuarioClient.buscarUsuarioPorEmail(email, token);

        // Cria e retorna um objeto UserDetails com base no usuário encontrado
        return org.springframework.security.core.userdetails.User
                .withUsername(usuario.getEmail()) // Define o nome de usuário como o e-mail
                .password(usuario.getSenha()) // A senha não é usada aqui (o token já foi validado) e o serviço de usuário não a retorna
                .build(); // Constrói o objeto UserDetails
    }
}
