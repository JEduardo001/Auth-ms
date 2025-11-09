package com.noteGestor.ms.auth_ms.dto;


import lombok.*;


@AllArgsConstructor
@NoArgsConstructor
@Builder
@Data
public class DtoResponseApi<T> {
    private Integer status;
    private String message;
    private T data;
}
