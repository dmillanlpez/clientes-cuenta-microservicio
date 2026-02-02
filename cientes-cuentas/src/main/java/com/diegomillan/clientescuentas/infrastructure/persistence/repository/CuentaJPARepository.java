package com.diegomillan.clientescuentas.infrastructure.persistence.repository;

import com.diegomillan.clientescuentas.infrastructure.persistence.entity.CuentaBancariaEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CuentaJPARepository  extends JpaRepository<CuentaBancariaEntity, Long> {

    List<CuentaBancariaEntity> findByCliente_Dni(String dniCliente);
}
