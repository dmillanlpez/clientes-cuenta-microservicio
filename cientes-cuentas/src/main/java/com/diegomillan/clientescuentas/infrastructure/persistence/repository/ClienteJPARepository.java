package com.diegomillan.clientescuentas.infrastructure.persistence.repository;

import com.diegomillan.clientescuentas.infrastructure.persistence.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteJPARepository extends JpaRepository<ClienteEntity, String> {
}
