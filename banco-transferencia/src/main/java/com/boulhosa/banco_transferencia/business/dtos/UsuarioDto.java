package com.boulhosa.banco_transferencia.business.dtos;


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
    private String email;
    private String senha;
}
