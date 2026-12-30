package com.boulhosa.usuario.controller;

import com.boulhosa.usuario.business.DTOS.LoginDto;
import com.boulhosa.usuario.business.DTOS.UsuarioDto;
import com.boulhosa.usuario.business.UsuarioService;
import com.boulhosa.usuario.insfrastructure.security.JwtUtil;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/usuario")
public class UsuarioController {

    private final UsuarioService usuarioService;
    private final AuthenticationManager authenticationManager;
    private final JwtUtil jwtUtil;

    @PostMapping
    public ResponseEntity<UsuarioDto> cadastrarUsuario( @Valid @RequestBody UsuarioDto usuarioDto) {
        return ResponseEntity.ok(usuarioService.cadastrarUsuario(usuarioDto));
    }

    @PostMapping("/login")
    public String login(@Valid @RequestBody LoginDto loginDto) {

        Authentication authentication = authenticationManager.authenticate(
                new org.springframework.security.authentication.UsernamePasswordAuthenticationToken(
                        loginDto.getEmail(),
                        loginDto.getSenha()
                )
        );

        return "Bearer " + jwtUtil.generateToken(authentication.getName());
    }

    @GetMapping("/email")
    public ResponseEntity<UsuarioDto> buscarUsuarioPorEmail(@RequestParam("email") String email,
                                                            @RequestHeader("Authorization") String token) {

        return ResponseEntity.ok(usuarioService.buscarUsuarioPorEmail(email));
    }

    @GetMapping("/cpf")
    public ResponseEntity<UsuarioDto> buscarUsuarioPorCpf(@RequestParam("cpf") String cpf,
                                                          @RequestHeader("Authorization") String token) {

        return ResponseEntity.ok(usuarioService.buscarUsuarioPorCpf(cpf));
    }

    @DeleteMapping("/{email}")
    public ResponseEntity<Void> deletarPorEmail(@PathVariable("email") String email,
                                                @RequestHeader("Authorization") String token) {

        usuarioService.deletarUsuarioPorEmail(email);
        return ResponseEntity.ok().build();
    }

    //atualizar usuario é usado com o atualiza conta no bff

    @PutMapping("/atualizar")
    public ResponseEntity<UsuarioDto> atualizarUsuario(@RequestBody UsuarioDto usuarioDto, @RequestHeader("Authorization") String token) {
        return ResponseEntity.ok(usuarioService.atualizarUsuario(token, usuarioDto));
    }
}
