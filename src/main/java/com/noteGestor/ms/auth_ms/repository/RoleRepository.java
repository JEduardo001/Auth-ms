package com.noteGestor.ms.auth_ms.repository;

import com.noteGestor.ms.auth_ms.entity.RoleEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.awt.print.Pageable;
import java.util.Optional;
import java.util.Set;

public interface RoleRepository extends JpaRepository<RoleEntity, Long> {
    Optional<RoleEntity> findByName(String name);
    boolean existsByNameAndIdNot(String name,Long idRole);

}
