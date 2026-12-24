package com.boulhosa.bff_banco_app.controller;

import com.boulhosa.bff_banco_app.business.DTOS.LoginDto;
import com.boulhosa.bff_banco_app.business.DTOS.UsuarioDto;
import com.boulhosa.bff_banco_app.business.services.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.apache.tomcat.util.net.openssl.ciphers.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/usuario")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @PostMapping
    public ResponseEntity<UsuarioDto> cadastrarUsuario(@Valid @RequestBody UsuarioDto usuarioDto) {
        return ResponseEntity.ok(usuarioService.cadastrarUsuario(usuarioDto));
    }

    @PostMapping("/login")
    public String login(@Valid @RequestBody LoginDto loginDto) {

        return usuarioService.login(loginDto);
    }

    @GetMapping("/email")
    public ResponseEntity<UsuarioDto> buscarUsuarioPorEmail(@RequestParam("email") String email,
                                                            @RequestHeader("Authorization") String token) {

        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email, token));
    }

    @GetMapping("/cpf")
    public ResponseEntity<UsuarioDto> buscarUsuarioPorCpf(@RequestParam("cpf") String cpf,
                                                          @RequestHeader("Authorization") String token) {

        return ResponseEntity.ok(usuarioService.buscarUsuarioPorCpf(cpf, token));
    }

    @DeleteMapping("/{email}")
    public ResponseEntity<Void> deletarPorEmail(@PathVariable("email") String email,
                                                @RequestHeader("Authorization") String token) {

        usuarioService.deletarUsuarioPorEmail(email, token);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/atualizar")
    public ResponseEntity<UsuarioDto> atualizarUsuario(@RequestBody UsuarioDto usuarioDto,
                                                       @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioService.atualizarUsuario(usuarioDto, token));
    }
}
