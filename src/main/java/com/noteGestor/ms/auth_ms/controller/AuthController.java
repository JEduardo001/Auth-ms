package com.noteGestor.ms.auth_ms.controller;

import com.noteGestor.ms.auth_ms.dto.DtoResponseApi;
import com.noteGestor.ms.auth_ms.dto.DtoResponseApiWithToken;
import com.noteGestor.ms.auth_ms.dto.entities.create.DtoCreateAuthUser;
import com.noteGestor.ms.auth_ms.dto.entities.update.DtoUpdateAuthUser;
import com.noteGestor.ms.auth_ms.entity.AuthEntity;
import com.noteGestor.ms.auth_ms.security.jwt.JwtService;
import com.noteGestor.ms.auth_ms.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;
    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;

    private AuthController(AuthService authService,AuthenticationManager authenticationManager,JwtService jwtService){
        this.authService = authService;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
    }

    @PostMapping("/login/{username}/{password}")
    public ResponseEntity<Object> login(@PathVariable String username, @PathVariable String password){
        System.out.println("logindsadasdsas");
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(username,password)
        );
        String token = jwtService.generateToken(username);

        return ResponseEntity.status(HttpStatus.OK).body(DtoResponseApiWithToken.builder()
                .message("logged")
                .status(HttpStatus.OK.value())
                .token(token).build()
        );
    }
    @PostMapping("/register")
    public ResponseEntity<Object> register(@Valid @RequestBody DtoCreateAuthUser data){
        AuthEntity auth = authService.register(data);
        return ResponseEntity.status(HttpStatus.OK).body(DtoResponseApi.builder()
                .message("User registred")
                .status(HttpStatus.OK.value())
                .data(auth).build()
        );
    }

    @GetMapping("/getAuthUser/{idUser}")
    public ResponseEntity<Object> getAuthUser(@PathVariable Long idUser){
        System.out.println("etreee");

        AuthEntity auth = authService.getAuthUserById(idUser);
        return ResponseEntity.status(HttpStatus.OK).body(DtoResponseApi.builder()
                .message("Auth obtained")
                .status(HttpStatus.OK.value())
                .data(auth).build()
        );
    }

    @PostMapping("/updateAuthUser")
    public ResponseEntity<Object> updateAuthUser(@Valid @RequestBody DtoUpdateAuthUser data){
        AuthEntity auth = authService.updateAuthUser(data);
        return ResponseEntity.status(HttpStatus.OK).body(DtoResponseApi.builder()
                .message("Updated auth user")
                .status(HttpStatus.OK.value())
                .data(auth).build()
        );
    }

    @PostMapping("/addUserRole/{idUser}/{idRole}")
    public ResponseEntity<Object> addUserRole(@PathVariable Long idUser, @PathVariable Long idRole){
       authService.addUserRole(idUser,idRole);
        return ResponseEntity.status(HttpStatus.OK).body(DtoResponseApi.builder()
                .message("Role added")
                .status(HttpStatus.OK.value())
                .build()
        );
    }

    @PostMapping("/removeUserRole/{idUser}/{idRole}")
    public ResponseEntity<Object> removeUserRole(@PathVariable Long idUser, @PathVariable Long idRole){
        authService.removeUserRole(idUser,idRole);
        return ResponseEntity.status(HttpStatus.OK).body(DtoResponseApi.builder()
                .message("Role removed")
                .status(HttpStatus.OK.value())
                .build()
        );
    }
}
