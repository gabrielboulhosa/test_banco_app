package com.boulhosa.banco_contas.infrastructure.entity;

import com.boulhosa.banco_contas.infrastructure.enums.TipoContaEnum;
import jakarta.persistence.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@Entity
@Table(name = "tb_contas")
public class ContasEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nome", nullable = false, length = 100)
    private String nome;

    @Column(name = "sobrenome", nullable = false, length = 100)
    private String sobrenome;

    @Column(name = "numero_conta", nullable = false, length = 20, unique = true)
    private String numeroConta;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_conta", nullable = false)
    private TipoContaEnum tipoContaEnum;

    @Column(name = "saldo", nullable = false)
    private Double saldo = 100.00;

    @Column(name = "usuario_id", nullable = false)
    private Long usuarioId;


}
