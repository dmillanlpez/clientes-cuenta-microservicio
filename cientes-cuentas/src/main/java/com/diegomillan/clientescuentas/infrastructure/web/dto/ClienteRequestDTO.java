package com.diegomillan.clientescuentas.infrastructure.web.dto;

import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record ClienteRequestDTO( @Pattern(regexp = "^[0-9]{8}[A-Za-z]$", message = "DNI inválido: debe tener 8 números y una letra")
                                 String dni,

                                 @NotBlank(message = "El nombre no puede estar vacío")
                                 @Size(max = 50, message = "El nombre no puede tener más de 50 caracteres")
                                 String nombre,

                                 @NotBlank(message = "El primer apellido no puede estar vacío")
                                 @Size(max = 50, message = "El primer apellido no puede tener más de 50 caracteres")
                                 String apellido1,

                                 @Size(max = 50, message = "El segundo apellido no puede tener más de 50 caracteres")
                                 String apellido2,

                                 @Past(message = "La fecha de nacimiento debe estar en el pasado") LocalDate fechaNacimiento )
{}
