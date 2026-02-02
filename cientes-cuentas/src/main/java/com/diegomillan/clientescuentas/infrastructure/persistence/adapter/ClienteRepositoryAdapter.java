package com.diegomillan.clientescuentas.infrastructure.persistence.adapter;

import com.diegomillan.clientescuentas.domain.model.Cliente;
import com.diegomillan.clientescuentas.domain.port.ClienteRepositoryPort;
import com.diegomillan.clientescuentas.infrastructure.persistence.entity.ClienteEntity;
import com.diegomillan.clientescuentas.infrastructure.persistence.repository.ClienteJPARepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class ClienteRepositoryAdapter implements ClienteRepositoryPort {

    private final ClienteJPARepository clienteJPARepository;


    @Override
    public List<Cliente> findAll() {
        return clienteJPARepository.findAll().stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public Optional<Cliente> findByDni(String dni) {
        return clienteJPARepository.findById(dni)
                .map(this::toDomain);
    }

    @Override
    public Cliente save(Cliente cliente) {
        ClienteEntity entity = toEntity(cliente);
        ClienteEntity savedEntity = clienteJPARepository.save(entity);
        return toDomain(savedEntity);
    }


    private Cliente toDomain(ClienteEntity entity){
        // las acc se cargan desde CuentaRepositoryPort
        return new Cliente(
                entity.getDni(),
                entity.getNombre(),
                entity.getApellido1(),
                entity.getApellido2(),
                entity.getFechaNacimiento()
        );
    }

    private ClienteEntity toEntity(Cliente cliente){
        ClienteEntity entity = new ClienteEntity();
        entity.setDni(cliente.getDni());
        entity.setNombre(cliente.getNombre());
        entity.setApellido1(cliente.getApellido1());
        entity.setApellido2(cliente.getApellido2());
        entity.setFechaNacimiento(cliente.getFechaNacimiento());
        return entity;
    }

}
