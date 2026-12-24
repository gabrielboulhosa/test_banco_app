package com.boulhosa.bff_banco_app.business.DTOS;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class LoginDto {

    @NotBlank(message = "O campo email não pode estar em branco")
    @Email(message = "O campo email deve ser um endereço de email válido")
    private String email;
    private String senha;
}
