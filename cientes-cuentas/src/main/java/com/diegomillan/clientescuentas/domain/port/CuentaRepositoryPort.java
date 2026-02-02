package com.diegomillan.clientescuentas.domain.port;

import com.diegomillan.clientescuentas.domain.model.CuentaBancaria;

import java.util.List;
import java.util.Optional;

public interface CuentaRepositoryPort {

    List<CuentaBancaria> findByDniCliente(String dniCliente);
    Optional<CuentaBancaria> findById(Long id);
    CuentaBancaria save(CuentaBancaria cuentaBancaria);
}
