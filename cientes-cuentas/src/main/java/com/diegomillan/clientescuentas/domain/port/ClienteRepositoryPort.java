package com.diegomillan.clientescuentas.domain.port;

import com.diegomillan.clientescuentas.domain.model.Cliente;

import java.util.List;
import java.util.Optional;

public interface ClienteRepositoryPort {

    List<Cliente> findAll();
    Optional<Cliente> findByDni(String dni);
    Cliente save(Cliente cliente);
}
