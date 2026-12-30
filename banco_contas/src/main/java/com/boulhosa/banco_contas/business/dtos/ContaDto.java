package com.boulhosa.banco_contas.business.dtos;

import com.boulhosa.banco_contas.infrastructure.enums.TipoContaEnum;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class ContaDto {
    private String nome;
    private String sobrenome;
    private String numeroConta;
    private TipoContaEnum tipoContaEnum;
    private Double saldo = 100.00;
    private Long usuarioId;
}
