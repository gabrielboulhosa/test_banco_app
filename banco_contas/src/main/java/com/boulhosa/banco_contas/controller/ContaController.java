package com.boulhosa.banco_contas.controller;

import com.boulhosa.banco_contas.business.dtos.ContaDto;
import com.boulhosa.banco_contas.business.services.ContasService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/conta")
@RequiredArgsConstructor
public class ContaController {

    private final ContasService contasService;

    @PostMapping
    public ResponseEntity<ContaDto> criarConta(@RequestBody ContaDto contaDto, @RequestHeader("Authorization") String token) {

        return ResponseEntity.ok(contasService.criarConta(contaDto, token));
    }

    @GetMapping("/numero/{numeroConta}")
    public ResponseEntity<ContaDto> buscarContaPorNumero(@PathVariable("numeroConta") String numeroConta,
                                         @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(contasService.buscarContaPorNumero(numeroConta, token));
    }

    @GetMapping("/{usuarioId}")
    public List<ContaDto> buscarContaPorUsuarioId(@PathVariable("usuarioId") Long usuarioId,
                                                  @RequestHeader("Authorization") String token) {
        return contasService.buscarPorUsuarioId(usuarioId, token);
    }

    @DeleteMapping("/deletar/{numeroConta}")
    public ResponseEntity<Void> deletarConta(@PathVariable("numeroConta") String numeroConta,
                                             @RequestHeader("Authorization") String token) {
        contasService.deletarContaPorNumero(numeroConta, token);
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/atualizar")
    public List<ContaDto> atualizarConta(@RequestHeader("Authorization") String token) {
        return contasService.atualizarConta(token);
    }

    @PostMapping("/sacar")
    public ResponseEntity<ContaDto> sacar(@RequestParam("numeroConta") String numeroConta,
                                          @RequestParam("valor") Double valor,
                                          @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(contasService.sacar(numeroConta, valor, token));
    }

    @PostMapping("/depositar")
    public ResponseEntity<ContaDto> depositar(@RequestParam("numeroConta") String numeroConta,
                                              @RequestParam("valor") Double valor) {
        return ResponseEntity.ok(contasService.depositar(numeroConta, valor));
    }

}
