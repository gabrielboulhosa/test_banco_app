package com.boulhosa.bff_banco_app.infrastructure.client;

import com.boulhosa.bff_banco_app.business.DTOS.LoginDto;
import com.boulhosa.bff_banco_app.business.DTOS.UsuarioDto;
import jakarta.validation.Valid;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "usuario", url = "${usuario.url}")
public interface UsuarioClient {

    @PostMapping("/usuario")
     UsuarioDto cadastrarUsuario(@Valid @RequestBody UsuarioDto usuarioDto);

    @PostMapping("/usuario/login")
     String login(@Valid @RequestBody LoginDto loginDto);

    @GetMapping("/usuario/email")
    UsuarioDto buscarUsuarioPorEmail(@RequestParam("email") String email,
                                     @RequestHeader("Authorization") String token);

    @GetMapping("/usuario/cpf")
    UsuarioDto buscarUsuarioPorCpf(@RequestParam("cpf") String cpf,
                                   @RequestHeader("Authorization") String token);

    @DeleteMapping("/usuario/{email}")
    Void deletarPorEmail(@PathVariable("email") String email,
                         @RequestHeader("Authorization") String token);


    @PutMapping("/usuario/atualizar")
    UsuarioDto atualizarUsuario(@RequestBody UsuarioDto usuarioDto,
                                @RequestHeader("Authorization") String token);

}
