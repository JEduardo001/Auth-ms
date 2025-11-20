package com.noteGestor.ms.auth_ms.dto.entities;



import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Set;

@AllArgsConstructor
@Data
public class DtoAllDataUser {
    private Long id;
    private String username;
    private String password;
    private String email;
    private LocalDateTime createdAt;
    private Set<Long> idNotes;
}
