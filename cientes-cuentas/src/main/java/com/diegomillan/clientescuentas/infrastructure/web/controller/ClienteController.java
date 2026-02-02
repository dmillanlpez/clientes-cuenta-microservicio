package com.diegomillan.clientescuentas.infrastructure.web.controller;

import com.diegomillan.clientescuentas.application.service.ClienteService;
import com.diegomillan.clientescuentas.infrastructure.web.dto.ClienteRequestDTO;
import com.diegomillan.clientescuentas.infrastructure.web.dto.ClienteResponseDTO;
import com.diegomillan.clientescuentas.infrastructure.web.mapper.ClienteMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@Tag(name = "Clientes", description = "Operaciones relacionadas con clientes")
@RestController
@RequestMapping("/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;
    private final ClienteMapper clienteMapper;

    @Operation(
            summary = "Crear un nuevo cliente",
            description = "Permite crear un nuevo cliente en el sistema"
    )
    @PostMapping
    public ResponseEntity<Void> crearCliente(@Valid @RequestBody ClienteRequestDTO dto) {
        clienteService.crearCliente(clienteMapper.toDomain(dto));
        return ResponseEntity.status(201).build();
    }

    @Operation(
            summary = "Obtener todos los clientes con sus cuentas",
            description = "Recupera una lista de todos los clientes junto con sus cuentas bancarias asociadas"
    )
    @GetMapping
    public List<ClienteResponseDTO> getAll() {
        return clienteService.obtenerTodosConCuentas()
                .stream()
                .map(clienteMapper::toResponse)
                .toList();
    }

    @Operation(
            summary = "Obtener clientes con saldo superior a una cantidad",
            description = "Recupera una lista de clientes que tienen al menos una cuenta con un saldo superior a la cantidad especificada"
    )
    @GetMapping("/con-cuenta-superior-a/{cantidad}")
    public List<ClienteResponseDTO> getCuentasSuperiores(@PathVariable Double cantidad) {
        return clienteService.obtenerConCuentasSuperiorA(cantidad)
                .stream()
                .map(clienteMapper::toResponse)
                .toList();
    }

    @Operation(
            summary = "Obtener clientes mayores de edad",
            description = "Recupera una lista de clientes que son mayores de edad"
    )
    @GetMapping("/mayores-de-edad")
    public List<ClienteResponseDTO> getMayoresDeEdad() {
        return clienteService.obtenerMayoresDeEdad()
                .stream() .map(clienteMapper::toResponse)
                .toList();
    }

    @Operation(
            summary = "Obtener cliente por DNI",
            description = "Recupera la información de un cliente específico utilizando su DNI"
    )
    @GetMapping("/{dni}") public ResponseEntity<ClienteResponseDTO> getPorDni(@PathVariable String dni) {
        return clienteService.obtenerPorDni(dni)
                .map(clienteMapper::toResponse)
                .map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
}
