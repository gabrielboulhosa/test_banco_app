package com.boulhosa.banco_transferencia.infrastructure.Client;

import com.boulhosa.banco_transferencia.business.dtos.UsuarioDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "usuario", url = "${usuario-service.url}")
public interface UsuarioClient {

    @GetMapping("/usuario/email")
    UsuarioDto buscarUsuarioPorEmail(@RequestParam("email") String email, @RequestHeader("Authorization") String token);

}
