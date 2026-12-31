package com.boulhosa.banco_transferencia.infrastructure.entity;

import com.boulhosa.banco_transferencia.infrastructure.enuns.StatusEnum;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "tb_transferencias")
public class Transferencia {

    @Id
    @Column
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "conta_origem", nullable = false, length = 20)
    private String contaOrigem;

    @Column(name = "conta_destino", nullable = false, length = 20)
    private String contaDestino;

    @Column(name = "valor", nullable = false)
    private Double valor;

    @Column(name = "data_transferencia", nullable = false)
    @JsonFormat(pattern = "dd-MM-yyyy HH:mm:ss")
    private LocalDateTime dataTransferencia;

    @Column(name = "status", nullable = false)
    @Enumerated(EnumType.STRING)
    private StatusEnum status;
}
