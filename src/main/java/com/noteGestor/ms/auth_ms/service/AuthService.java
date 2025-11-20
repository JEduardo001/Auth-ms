package com.noteGestor.ms.auth_ms.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.noteGestor.ms.auth_ms.client.UserClientMS;
import com.noteGestor.ms.auth_ms.dto.DtoResponseApi;
import com.noteGestor.ms.auth_ms.dto.entities.DtoAllDataUser;
import com.noteGestor.ms.auth_ms.dto.entities.DtoUser;
import com.noteGestor.ms.auth_ms.dto.entities.create.DtoCreateAuthUser;
import com.noteGestor.ms.auth_ms.dto.entities.create.DtoCreateUser;
import com.noteGestor.ms.auth_ms.dto.entities.update.DtoUpdateAuthUser;
import com.noteGestor.ms.auth_ms.entity.AuthEntity;
import com.noteGestor.ms.auth_ms.entity.RoleEntity;
import com.noteGestor.ms.auth_ms.exception.customExceptions.ExceptionEmailAlreadyInUse;
import com.noteGestor.ms.auth_ms.exception.customExceptions.ExceptionNameRoleAlreadyInUse;
import com.noteGestor.ms.auth_ms.exception.customExceptions.ExceptionNotUserFound;
import com.noteGestor.ms.auth_ms.exception.customExceptions.ExceptionUsernameAlreadyInUse;
import com.noteGestor.ms.auth_ms.repository.AuthRepository;
import com.noteGestor.ms.auth_ms.security.PasswordEncoderImpl;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.Set;
import java.time.*;


@Service
public class AuthService {

    private final AuthRepository userRepository;
    private final RoleService roleService;
    private final PasswordEncoder passwordEncoder;
    private final UserClientMS userClientMS;
    private final ObjectMapper objectMapper;

    private AuthService(AuthRepository userRepository,RoleService roleService,PasswordEncoder passwordEncoder,UserClientMS userClientMS,ObjectMapper objectMapper){
        this.userRepository = userRepository;
        this.roleService = roleService;
        this.passwordEncoder = passwordEncoder;
        this.userClientMS = userClientMS;
        this.objectMapper = objectMapper;
    }

    public AuthEntity register(DtoCreateAuthUser data){

        userRepository.findByUsername(data.getUsername())
                .ifPresent(r -> { throw new ExceptionUsernameAlreadyInUse();});

        userRepository.findByEmail(data.getEmail())
                .ifPresent(r -> { throw new ExceptionEmailAlreadyInUse();});

       userClientMS.registerUser(data.getUsername());

        String passwordHashed = passwordEncoder.encode(data.getPassword());
        return userRepository.save(AuthEntity.builder()
                .username(data.getUsername())
                .password(passwordHashed)
                .email(data.getEmail())
                .roles(new HashSet<>())
                .createdAt(LocalDateTime.now())
                .build()
        );
    }

    public AuthEntity getAuthUserByUsername(String username){
        return userRepository.findByUsername(username).orElseThrow(ExceptionNotUserFound::new);
    }

    public AuthEntity getAuthUserById(Long idUser){
        return userRepository.findById(idUser).orElseThrow(ExceptionNotUserFound::new);
    }

    public DtoAllDataUser getAuthWithAllData(String username){
        AuthEntity auth = userRepository.findByUsername(username).orElseThrow(ExceptionNotUserFound::new);

        DtoResponseApi response = userClientMS.getUserNotes(username);

        Set<Long> idNotes = objectMapper.convertValue(
                response.getData(),
                new TypeReference<Set<Long>>() {}
        );
        DtoAllDataUser dataUser = objectMapper.convertValue(auth,DtoAllDataUser.class);
        dataUser.setIdNotes(idNotes);

        return dataUser;
    }

    public AuthEntity updateAuthUser(DtoUpdateAuthUser data){
        getAuthUserById(data.getId());

        if (userRepository.existsByUsernameAndIdNot(data.getUsername(), data.getId()))
            throw new ExceptionUsernameAlreadyInUse();

        if (userRepository.existsByEmailAndIdNot(data.getEmail(), data.getId()))
            throw new ExceptionEmailAlreadyInUse();

        AuthEntity auth = getAuthUserById(data.getId());
        auth.setUsername(data.getUsername());
        auth.setId(data.getId());
        auth.setEmail(data.getEmail());

        userRepository.save(auth);
        return auth;
    }

    public void addUserRole(Long idUser, Long idRole){
        AuthEntity auth = getAuthUserById(idUser);
        RoleEntity role = roleService.getRoleById(idRole);
        auth.addRole(role);
        userRepository.save(auth);
    }

    public void removeUserRole(Long idUser, Long idRole){
        AuthEntity auth = getAuthUserById(idUser);
        RoleEntity role = roleService.getRoleById(idRole);
        auth.removeRole(role);
        userRepository.save(auth);
    }

    public void updateUserPassword(Long idUser, String password){
        AuthEntity auth = getAuthUserById(idUser);
        //hashear contrasena y guardar
    }

}
