package com.diegomillan.clientescuentas.infrastructure.web.dto;

import java.time.LocalDate;

public record ClienteResponseDTO( String dni, String nombre, String apellido1, String apellido2, LocalDate fechaNacimiento ) {
    
}
