package com.boulhosa.bff_banco_app.controller;

import com.boulhosa.bff_banco_app.business.DTOS.ContaDto;
import com.boulhosa.bff_banco_app.business.services.ContaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/conta")
@RequiredArgsConstructor
public class ContaController {

    private final ContaService contaService;


    @PostMapping
    public ResponseEntity<ContaDto> criarConta(@RequestBody ContaDto contaDto, @RequestHeader("Authorization") String token) {

        return ResponseEntity.ok(contaService.criarConta(contaDto, token));
    }

    @GetMapping("/numero/{numeroConta}")
    public ResponseEntity<ContaDto> buscarContaPorNumero(@PathVariable("numeroConta") String numeroConta,
                                                         @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(contaService.buscarContaPorNumero(numeroConta, token));
    }

    @GetMapping("/{usuarioId}")
    public List<ContaDto> buscarContaPorUsuarioId(@PathVariable("usuarioId") Long usuarioId,
                                                  @RequestHeader("Authorization") String token) {
        return contaService.buscarContaPorUsuarioId(usuarioId, token);
    }

    @DeleteMapping("/deletar/{numeroConta}")
    public ResponseEntity<Void> deletarConta(@PathVariable("numeroConta") String numeroConta,
                                             @RequestHeader("Authorization") String token) {
        contaService.deletarContaPorNumero(numeroConta, token);
        return ResponseEntity.noContent().build();
    }

}
