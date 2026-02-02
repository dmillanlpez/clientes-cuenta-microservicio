package com.diegomillan.clientescuentas.infrastructure.web.dto;

public record CuentaResponseDTO(
        Long id,
        String dniCliente,
        String tipoCuenta,
        Double total)
{
}
