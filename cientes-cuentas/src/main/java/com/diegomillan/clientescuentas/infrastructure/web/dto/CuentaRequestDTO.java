package com.diegomillan.clientescuentas.infrastructure.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;

public record CuentaRequestDTO(

        @NotBlank(message = "El DNI del cliente no puede estar vacío")
        String dniCliente,

        @NotBlank(message = "El tipo de cuenta no puede estar vacío")
        String tipoCuenta,

        @NotNull(message = "El total no puede ser nulo")
        @PositiveOrZero(message = "El total debe ser mayor o igual a 0")
        Double total

)
{ }

