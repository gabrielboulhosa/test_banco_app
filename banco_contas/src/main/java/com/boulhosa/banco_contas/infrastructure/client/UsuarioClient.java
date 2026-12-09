package com.boulhosa.banco_contas.infrastructure.client;

import com.boulhosa.banco_contas.business.dtos.UsuarioDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "usuario-service", url = "${usuario-service.url}")
public interface UsuarioClient {

    @GetMapping("/usuario/email")
    UsuarioDto buscarUsuarioPorEmail(@RequestParam("email") String email, @RequestHeader("Authorization") String token);

}
