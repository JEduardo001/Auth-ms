package com.noteGestor.ms.auth_ms.dto.entities.update;

import com.noteGestor.ms.auth_ms.entity.RoleEntity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

import static com.noteGestor.ms.auth_ms.constants.messages.notValidParams.MessagesNotValidParams.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class DtoUpdateAuthUser {
    @NotNull
    private Long id;
    @NotBlank(message = UsernameNotValid)
    private String username;
    @Email(message = emailNotValid)
    private String email;
}
