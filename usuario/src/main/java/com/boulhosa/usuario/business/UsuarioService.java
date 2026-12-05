package com.boulhosa.usuario.business;

import com.boulhosa.usuario.business.DTOS.UsuarioDto;
import com.boulhosa.usuario.business.converter.UsuarioConverter;
import com.boulhosa.usuario.insfrastructure.entity.Usuario;
import com.boulhosa.usuario.insfrastructure.exeptions.CpfJaCadastradoExeption;
import com.boulhosa.usuario.insfrastructure.exeptions.EmailJaCadastradoException;
import com.boulhosa.usuario.insfrastructure.repository.UsuarioRepository;
import com.boulhosa.usuario.insfrastructure.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioConverter usuarioConverter;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;


    public UsuarioDto cadastrarUsuario(UsuarioDto usuarioDto){
        // valida um usuario.

       isValidCpf(usuarioDto.getCpf());
       isValidEmail(usuarioDto.getEmail());
       isValidPassword(usuarioDto.getSenha());


        emailJaCadastrado(usuarioDto.getEmail());
        cpfJaCadastrado(usuarioDto.getCpf());
        usuarioDto.setSenha(passwordEncoder.encode(usuarioDto.getSenha()));

        Usuario usuario = usuarioRepository.save(usuarioConverter.paraEntity(usuarioDto));

        return usuarioConverter.paraDto(usuario);
    }

    private void emailJaCadastrado(String email) {

        if (usuarioRepository.existsByEmail(email)) {
            throw new EmailJaCadastradoException("Email já cadastrado: " + email);
        }

    }

    private void cpfJaCadastrado(String cpf) {

        if (usuarioRepository.existsByCpf(cpf)) {
            throw new CpfJaCadastradoExeption("CPF já cadastrado: " + cpf);
        }
    }

    public UsuarioDto buscarUsuarioPorEmail(String email){

        Usuario usuario = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado com o email: " + email));

        return usuarioConverter.paraDto(usuario);
    }

    public UsuarioDto buscarUsuarioPorCpf(String cpf){

        Usuario usuario = usuarioRepository.findByCpf(cpf)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado com o CPF: " + cpf));

        return usuarioConverter.paraDto(usuario);
    }

    public void deletarUsuarioPorEmail(String email) {
        if (!usuarioRepository.existsByEmail(email)){
            throw new IllegalArgumentException("Usuário não encontrado com o email: " + email);
        }
        usuarioRepository.deleteByEmail(email);
    }

    public UsuarioDto atualizarUsuario(String token, UsuarioDto usuarioDto) {

        String email = jwtUtil.extractUsername(token.substring(7)); // Remove "Bearer " do token
        Usuario usuarioExistente = usuarioRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado com o email: " + email));

        if (usuarioDto.getCpf() != null) {
            isValidCpf(usuarioDto.getCpf());
            if (!usuarioDto.getCpf().equals(usuarioExistente.getCpf())) {
                cpfJaCadastrado(usuarioDto.getCpf());
            }
        }
        if (usuarioDto.getSenha() != null) {
            isValidPassword(usuarioDto.getSenha());
        }
        if (usuarioDto.getEmail() != null) {
            isValidEmail(usuarioDto.getEmail());
            if (!usuarioDto.getEmail().equals(usuarioExistente.getEmail())) {
                emailJaCadastrado(usuarioDto.getEmail());
            }
        }

        usuarioDto.setSenha(usuarioDto.getSenha() != null ? passwordEncoder.encode(usuarioDto.getSenha()) : null);



        return usuarioConverter.paraDto(
                usuarioRepository.save(usuarioConverter.updateUsuario(usuarioExistente, usuarioDto))
        );

    }

    private void isValidCpf(String cpf) {
        if (cpf == null || !cpf.matches("\\d{11}")) {
            throw new IllegalArgumentException("CPF inválido: " + cpf);
        }
    }

    private void isValidPassword(String password) {
        if (password == null || password.length() < 6 || password.isBlank()) {
            throw new IllegalArgumentException("Senha inválida.");
        }
    }

    private void isValidEmail(String email) {
        if (email == null ||
                !email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9-]+(\\.[A-Za-z0-9-]+)+$")) {
            throw new IllegalArgumentException("Email inválido: " + email);
        }
    }
}
