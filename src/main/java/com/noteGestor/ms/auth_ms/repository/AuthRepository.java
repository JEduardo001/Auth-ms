package com.noteGestor.ms.auth_ms.repository;

import com.noteGestor.ms.auth_ms.entity.AuthEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.Optional;

public interface AuthRepository extends JpaRepository<AuthEntity,Long> {

    Optional<AuthEntity> findByUsername(String username);
    boolean existsByUsernameAndIdNot(String username,Long idUser);
    boolean existsByEmailAndIdNot(String email, Long idUser);
    Optional<AuthEntity> findByEmail(String email);
}
