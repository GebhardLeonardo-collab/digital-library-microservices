package com.library.svc.members.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class MemberRequest {
    @NotBlank (message = "El nombre es obligatorio")
    private String name;

    @Email(message = "Formato de email inválido")
    @NotBlank (message = "El email es obligatorio")
    private String email;

    @NotBlank (message = "El tipo de miembro es obligatorio")
    private String memberType;
}
