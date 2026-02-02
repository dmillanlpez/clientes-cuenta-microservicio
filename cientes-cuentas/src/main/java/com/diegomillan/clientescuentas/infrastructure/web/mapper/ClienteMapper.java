package com.diegomillan.clientescuentas.infrastructure.web.mapper;

import com.diegomillan.clientescuentas.domain.model.Cliente;
import com.diegomillan.clientescuentas.infrastructure.web.dto.ClienteRequestDTO;
import com.diegomillan.clientescuentas.infrastructure.web.dto.ClienteResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public Cliente toDomain(ClienteRequestDTO dto) {
        return new Cliente(
                dto.dni(),
                dto.nombre(),
                dto.apellido1(),
                dto.apellido2(),
                dto.fechaNacimiento()
        );
    }

    public ClienteResponseDTO toResponse(Cliente cliente) {
        return new ClienteResponseDTO(
                cliente.getDni(),
                cliente.getNombre(),
                cliente.getApellido1(),
                cliente.getApellido2(),
                cliente.getFechaNacimiento()
        );
    }

}
