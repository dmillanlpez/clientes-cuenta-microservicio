package com.diegomillan.clientescuentas.infrastructure.web.mapper;

import com.diegomillan.clientescuentas.domain.model.CuentaBancaria;
import com.diegomillan.clientescuentas.infrastructure.web.dto.CuentaRequestDTO;
import com.diegomillan.clientescuentas.infrastructure.web.dto.CuentaResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class CuentaMapper {

    public CuentaBancaria toDomain(CuentaRequestDTO dto) {
        return new CuentaBancaria(
                null, // generado por h2
                dto.dniCliente(),
                dto.total(),
                dto.tipoCuenta()
        );
    }

    public CuentaResponseDTO toResponse(CuentaBancaria cuenta) {
        return new CuentaResponseDTO(
                cuenta.getId(),
                cuenta.getDniCliente(),
                cuenta.getTipoCuenta(),
                cuenta.getTotal()
        );
    }
}
