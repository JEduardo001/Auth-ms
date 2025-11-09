package com.noteGestor.ms.auth_ms.service;

import com.noteGestor.ms.auth_ms.entity.AuthEntity;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final AuthService authService;

    public UserDetailsServiceImpl(AuthService authService){
        this.authService = authService;
    }

    @Override
    public UserDetails loadUserByUsername(String username) {

        AuthEntity authUser = authService.getAuthUserByUsername(username);

        List<SimpleGrantedAuthority> authorities = authUser.getRoles().stream().map(r -> new SimpleGrantedAuthority(r.getName())).toList();

        return User.builder()
                .username(authUser.getUsername())
                .password(authUser.getPassword())
                .authorities(authorities)
                .build();
    }
}
