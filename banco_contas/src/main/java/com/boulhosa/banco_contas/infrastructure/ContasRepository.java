package com.boulhosa.banco_contas.infrastructure;

import com.boulhosa.banco_contas.infrastructure.entity.ContasEntity;
import com.boulhosa.banco_contas.infrastructure.enums.TipoContaEnum;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContasRepository extends JpaRepository<ContasEntity, Long> {

    boolean existsByUsuarioIdAndTipoContaEnum(
            Long usuarioId,
            TipoContaEnum tipoContaEnum
    );

    boolean existsByNumeroConta(String numeroConta);

    Optional<ContasEntity> findByNumeroConta(String numeroConta);

    List<ContasEntity> findAllByUsuarioId(Long usuarioId);

    @Transactional
    void deleteByNumeroConta(String numeroConta);


}
