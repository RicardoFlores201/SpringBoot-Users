package com.testing.learning.users.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserRequestDTO {

    @NotBlank(message = "El nombre es obligatorio")
    private String firstName;

    @NotBlank(message = "El apellido es obligatorio")
    private String lastName;

    @NotBlank(message = "El email es obligatorio")
    @Email(message = "El email no tiene un formato válido")
    private String email;

    @NotBlank(message = "El país es obligatorio")
    private String country;

    private String website;

    @NotBlank(message = "El username es obligatorio")
    private String username;

    @Min(value = 0, message = "Los followers no pueden ser negativos")
    private Integer followers;

    @Min(value = 0, message = "Los following no pueden ser negativos")
    private Integer following;
}
