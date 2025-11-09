package com.noteGestor.ms.auth_ms.controller;

import com.noteGestor.ms.auth_ms.dto.DtoResponseApi;
import com.noteGestor.ms.auth_ms.dto.entities.create.DtoCreateRole;
import com.noteGestor.ms.auth_ms.dto.entities.update.DtoUpdateAuthUser;
import com.noteGestor.ms.auth_ms.entity.AuthEntity;
import com.noteGestor.ms.auth_ms.entity.RoleEntity;
import com.noteGestor.ms.auth_ms.service.RoleService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/role")
public class RoleController {

    private final RoleService roleService;

    public RoleController(RoleService roleService){
        this.roleService = roleService;
    }


    @PostMapping("/createRole")
    public ResponseEntity<Object> getRole(@Valid @RequestBody DtoCreateRole data){
        RoleEntity role = roleService.createRole(data);
        return ResponseEntity.status(HttpStatus.OK).body(DtoResponseApi.builder()
                .message("Role created")
                .status(HttpStatus.OK.value())
                .data(role).build()
        );
    }

    @GetMapping("/getRole/{idRole}")
    public ResponseEntity<Object> getRole(@PathVariable Long idRole){
        RoleEntity role = roleService.getRoleById(idRole);
        return ResponseEntity.status(HttpStatus.OK).body(DtoResponseApi.builder()
                .message("Role obtained")
                .status(HttpStatus.OK.value())
                .data(role).build()
        );
    }

    @GetMapping("/getAllRoles/{page}")
    public ResponseEntity<Object> getAllRoles(@PathVariable  Integer page){
        return ResponseEntity.status(HttpStatus.OK).body(DtoResponseApi.builder()
                .message("All roles obtained")
                .status(HttpStatus.OK.value())
                .data(roleService.getAllRoles(page)).build()
        );
    }

    @PostMapping("/updateNameRole/{idRole}/{newName}")
    public ResponseEntity<Object> updateNameRole(@PathVariable Long idRole, @PathVariable String newName){
        RoleEntity role = roleService.updateNameRole(idRole,newName);
        return ResponseEntity.status(HttpStatus.OK).body(DtoResponseApi.builder()
                .message("Updated name role")
                .status(HttpStatus.OK.value())
                .data(role).build()
        );
    }

    @PostMapping("/updateStatus/{idRole}/{active}")
    public ResponseEntity<Object> updateStatusRole(@PathVariable Long idRole, @PathVariable Boolean active){
        RoleEntity role = roleService.updateActive(idRole,active);
        return ResponseEntity.status(HttpStatus.OK).body(DtoResponseApi.builder()
                .message("Updated active role")
                .status(HttpStatus.OK.value())
                .data(role).build()
        );
    }

    @DeleteMapping("/deleteRole/{idRole}")
    public ResponseEntity<Object> deleteRole(@PathVariable Long idRole){
        roleService.deleteRole(idRole);
        return ResponseEntity.status(HttpStatus.OK).body(DtoResponseApi.builder()
                .message("Delete role")
                .status(HttpStatus.OK.value())
                .build()
        );
    }
}
