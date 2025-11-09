package com.noteGestor.ms.auth_ms.dto.entities.create;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import static com.noteGestor.ms.auth_ms.constants.messages.notValidParams.MessagesNotValidParams.notValidNameRole;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class DtoCreateRole {
    @NotBlank(message = notValidNameRole)
    private String name;
    @NotNull
    private Boolean active;
}
