package com.noteGestor.ms.auth_ms.service;

import com.noteGestor.ms.auth_ms.dto.entities.create.DtoCreateRole;
import com.noteGestor.ms.auth_ms.entity.RoleEntity;
import com.noteGestor.ms.auth_ms.exception.customExceptions.ExceptionNameRoleAlreadyInUse;
import com.noteGestor.ms.auth_ms.exception.customExceptions.ExceptionRoleNotFound;
import com.noteGestor.ms.auth_ms.exception.customExceptions.ExceptionUsernameAlreadyInUse;
import com.noteGestor.ms.auth_ms.repository.RoleRepository;
import org.apache.el.stream.Optional;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
public class RoleService {

    private final RoleRepository roleRepository;

    public RoleService(RoleRepository roleRepository){
        this.roleRepository = roleRepository;
    }

    public RoleEntity getRoleById(Long idRole) {
        return roleRepository.findById(idRole).orElseThrow(ExceptionRoleNotFound::new);
    }

    public RoleEntity createRole(DtoCreateRole data){

        roleRepository.findByName(data.getName())
                .ifPresent(r -> { throw new ExceptionNameRoleAlreadyInUse();});

        return roleRepository.save(RoleEntity.builder()
                .name(data.getName())
                .active(data.getActive())
                .build());
    }

    public RoleEntity getRoleByName(String name){
        return roleRepository.findByName(name).orElseThrow(ExceptionNameRoleAlreadyInUse::new);
    }

    public Page<RoleEntity> getAllRoles(Integer page) {
        return roleRepository.findAll(PageRequest.of(page,10));
    }

    public RoleEntity updateNameRole(Long idRole,String newName){
        if (roleRepository.existsByNameAndIdNot(newName,idRole))
            throw new ExceptionNameRoleAlreadyInUse();

        RoleEntity role = getRoleById(idRole);
        role.setName(newName);
        return roleRepository.save(role);
    }

    public RoleEntity updateActive(Long idRole,Boolean status){
        RoleEntity role = getRoleById(idRole);
        role.setActive(status);
        return roleRepository.save(role);
    }

    public void deleteRole(Long idRole){
        roleRepository.delete(getRoleById(idRole));
    }
}
