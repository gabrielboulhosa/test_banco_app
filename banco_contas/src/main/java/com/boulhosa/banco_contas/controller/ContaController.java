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
    public ResponseEntity<ContaDto> buscarContaPorNumero(@RequestParam("numeroConta") String numeroConta,
                                         @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(contasService.buscarContaPorNumero(numeroConta));
    }

    @GetMapping("/{usuarioId}")
    public ResponseEntity<ContaDto> buscarContaPorUsuarioId(@PathVariable("usuarioId") Long usuarioId,
                                            @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(contasService.buscarPorUsuarioId(usuarioId));
    }

    @DeleteMapping("/deletar/{numeroConta}")
    public ResponseEntity<Void> deletarConta(@PathVariable("numeroConta") String numeroConta,
                                             @RequestHeader("Authorization") String token) {
        contasService.deletarContaPorNumero(numeroConta);
        return ResponseEntity.noContent().build();
    }
}
