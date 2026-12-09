package com.boulhosa.usuario.business.DTOS;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Setter
@Getter
@Builder
public class UsuarioDto {

    private Long id;
    private String nome;
    private String sobrenome;
    private String cpf;
    @NotBlank(message = "O campo email não pode estar em branco")
    @Email(message = "O campo email deve ser um endereço de email válido")
    private String email;
    private String senha;
}
