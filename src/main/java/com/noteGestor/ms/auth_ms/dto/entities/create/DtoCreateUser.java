package com.noteGestor.ms.auth_ms.dto.entities.create;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Builder
@NoArgsConstructor
@Data
public class DtoCreateUser {
    @NotNull
    private Long idUser;
    @NotBlank
    private String username;
}
