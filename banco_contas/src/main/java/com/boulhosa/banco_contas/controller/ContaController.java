package com.boulhosa.banco_contas.controller;

import com.boulhosa.banco_contas.business.dtos.ContaDto;
import com.boulhosa.banco_contas.business.services.ContasService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/conta")
@RequiredArgsConstructor
public class ContaController {

    private final ContasService contasService;

    @PostMapping
    public ResponseEntity<ContaDto> criarConta(@RequestBody ContaDto contaDto, @RequestHeader("Authorization") String token) {

        return ResponseEntity.ok(contasService.criarConta(contaDto, token));
    }

    @GetMapping
    public ContaDto buscarContaPorNumero(@RequestParam("numeroConta") String numeroConta,
                                         @RequestHeader("Authorization") String token) {
        return contasService.buscarContaPorNumero(numeroConta);
    }
}
