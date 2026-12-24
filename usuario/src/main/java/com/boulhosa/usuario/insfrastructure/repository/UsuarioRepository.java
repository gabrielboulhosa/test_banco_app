package com.boulhosa.usuario.insfrastructure.repository;

import com.boulhosa.usuario.insfrastructure.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    boolean existsByEmail(String email);

    boolean existsByCpf(String cpf);

   Optional<Usuario> findByEmail(String email);

   Optional<Usuario> findByCpf(String cpf);

    @Transactional
    void deleteByEmail(String email);
}
