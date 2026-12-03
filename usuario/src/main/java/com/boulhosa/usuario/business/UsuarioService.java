package com.boulhosa.usuario.business;

import com.boulhosa.usuario.business.DTOS.UsuarioDto;
import com.boulhosa.usuario.business.converter.UsuarioConverter;
import com.boulhosa.usuario.insfrastructure.entity.Usuario;
import com.boulhosa.usuario.insfrastructure.exeptions.CpfJaCadastradoExeption;
import com.boulhosa.usuario.insfrastructure.exeptions.EmailJaCadastradoException;
import com.boulhosa.usuario.insfrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioConverter usuarioConverter;
    private final PasswordEncoder passwordEncoder;


    public UsuarioDto cadastrarUsuario(UsuarioDto usuarioDto){

        if (usuarioDto.getCpf() == null || !usuarioDto.getCpf().matches("\\d{11}")) {
            throw new IllegalArgumentException("CPF inválido: " + usuarioDto.getCpf());

        } else if (usuarioDto.getSenha() == null
                || usuarioDto.getSenha().length() < 6
                || usuarioDto.getSenha().isBlank()) {
            throw new IllegalArgumentException("Senha inválida. A senha deve ter pelo menos 6 caracteres.");

        }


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
}
