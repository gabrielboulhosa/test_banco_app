package com.boulhosa.bff_banco_app.infrastructure.client;

import com.boulhosa.bff_banco_app.business.DTOS.ContaDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "conta", url = "${conta.url}")
public interface ContaClient {

    @PostMapping("/conta")
    ContaDto criarConta(@RequestBody ContaDto contaDto,
                        @RequestHeader("Authorization") String token);

    @GetMapping("/conta/numero/{numeroConta}")
    ContaDto buscarContaPorNumero(@PathVariable("numeroConta") String numeroConta,
                                  @RequestHeader("Authorization") String token);

    @GetMapping("/conta/usuario/{usuarioId}")
    List<ContaDto> buscarContaPorUsuarioId(@PathVariable("usuarioId") Long usuarioId,
                                           @RequestHeader("Authorization") String token);

    @DeleteMapping("/conta/deletar/{numeroConta}")
    Void deletarConta(@PathVariable("numeroConta") String numeroConta,
                                             @RequestHeader("Authorization") String token);

    @PutMapping("/conta/atualizar")
    List<ContaDto> atualizarConta(@RequestHeader("Authorization") String token);
}
