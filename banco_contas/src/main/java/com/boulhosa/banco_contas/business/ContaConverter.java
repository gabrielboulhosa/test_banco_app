package com.boulhosa.banco_contas.business;

import com.boulhosa.banco_contas.business.dtos.ContaDto;
import com.boulhosa.banco_contas.infrastructure.entity.ContasEntity;
import org.springframework.stereotype.Component;

@Component
public class ContaConverter {

    public ContaDto paraDto(ContasEntity contaEntity) {
        return ContaDto.builder()
                .nome(contaEntity.getNome())
                .sobrenome(contaEntity.getSobrenome())
                .numeroConta(contaEntity.getNumeroConta())
                .tipoContaEnum(contaEntity.getTipoContaEnum())
                .saldo(contaEntity.getSaldo())
                .usuarioId(contaEntity.getUsuarioId())
                .build();
    }

    public ContasEntity paraEntity(ContaDto contaDto) {
        return ContasEntity.builder()
                .nome(contaDto.getNome())
                .sobrenome(contaDto.getSobrenome())
                .numeroConta(contaDto.getNumeroConta())
                .tipoContaEnum(contaDto.getTipoContaEnum())
                .saldo(contaDto.getSaldo())
                .usuarioId(contaDto.getUsuarioId())
                .build();
    }
}
