package com.noteGestor.ms.auth_ms.dto.entities.create;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import static com.noteGestor.ms.auth_ms.constants.messages.notValidParams.MessagesNotValidParams.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class DtoCreateAuthUser {
    @NotBlank(message = UsernameNotValid)
    private String username;
    @NotBlank(message = passwordNotValid)
    @Size(min = 5,max = 25)
    private String password;
    @Email(message = emailNotValid)
    @NotBlank
    private String email;
}
