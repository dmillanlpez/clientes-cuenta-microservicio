package com.diegomillan.clientescuentas.infrastructure.web.controller;


import com.diegomillan.clientescuentas.application.service.CuentaService;
import com.diegomillan.clientescuentas.infrastructure.web.dto.ActualizarSaldoDTO;
import com.diegomillan.clientescuentas.infrastructure.web.dto.CuentaRequestDTO;
import com.diegomillan.clientescuentas.infrastructure.web.dto.CuentaResponseDTO;
import com.diegomillan.clientescuentas.infrastructure.web.mapper.CuentaMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Tag(name = "Cuentas", description = "Operaciones relacionadas con cuentas bancarias")
@RestController
@RequestMapping("/cuentas")
@RequiredArgsConstructor
public class CuentaController {

    private final CuentaService cuentaService;
    private final CuentaMapper cuentaMapper;

    @Operation(
            summary = "Crear una nueva cuenta bancaria",
            description = "Permite crear una nueva cuenta bancaria para un cliente existente o nuevo"
    )
    @PostMapping public ResponseEntity<CuentaResponseDTO> crearCuenta(@Valid @RequestBody CuentaRequestDTO dto) {
        var cuenta = cuentaMapper.toDomain(dto);
        var creada = cuentaService.crearCuenta(cuenta);
        return ResponseEntity.status(201).body(cuentaMapper.toResponse(creada)); }

    @Operation(
            summary = "Actualizar el saldo de una cuenta bancaria",
            description = "Permite actualizar el saldo de una cuenta bancaria existente"
    )
    @PutMapping("/{idCuenta}") public ResponseEntity<CuentaResponseDTO> actualizarSaldo(@PathVariable Long idCuenta, @RequestBody ActualizarSaldoDTO dto ) {
        return cuentaService.actualizarSaldo(idCuenta, dto.nuevoSaldo())
                .map(cuentaMapper::toResponse)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @Operation(
            summary = "Obtener cuentas bancarias por DNI de cliente",
            description = "Recupera una lista de cuentas bancarias asociadas a un cliente específico identificado por su DNI"
    )
    @GetMapping("/por-cliente/{dni}")
    public ResponseEntity<List<CuentaResponseDTO>> obtenerCuentasPorCliente(@PathVariable String dni) {
        var cuentas = cuentaService.obtenerCuentasPorDni(dni)
                .stream() .map(cuentaMapper::toResponse) .toList();
        return ResponseEntity.ok(cuentas);
    }
}
