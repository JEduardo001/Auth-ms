package com.noteGestor.ms.auth_ms.dto;


import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class DtoResponseApiWithToken {
    private Integer status;
    private String message;
    private String token;
}
