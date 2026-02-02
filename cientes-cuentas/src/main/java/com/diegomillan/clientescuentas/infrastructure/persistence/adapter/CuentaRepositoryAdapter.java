package com.diegomillan.clientescuentas.infrastructure.persistence.adapter;

import com.diegomillan.clientescuentas.domain.model.CuentaBancaria;
import com.diegomillan.clientescuentas.domain.port.CuentaRepositoryPort;
import com.diegomillan.clientescuentas.infrastructure.persistence.entity.ClienteEntity;
import com.diegomillan.clientescuentas.infrastructure.persistence.entity.CuentaBancariaEntity;
import com.diegomillan.clientescuentas.infrastructure.persistence.repository.ClienteJPARepository;
import com.diegomillan.clientescuentas.infrastructure.persistence.repository.CuentaJPARepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class CuentaRepositoryAdapter implements CuentaRepositoryPort {

    private final CuentaJPARepository cuentaJPARepository;
    private final ClienteJPARepository clienteJPARepository;


    @Override
    public List<CuentaBancaria> findByDniCliente(String dniCliente) {
        return cuentaJPARepository.findByCliente_Dni(dniCliente).stream()
                .map(this::toDomain)
                .toList();
    }

    @Override
    public Optional<CuentaBancaria> findById(Long id) {
        return cuentaJPARepository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public CuentaBancaria save(CuentaBancaria cuentaBancaria) {

        ClienteEntity clienteEntity = clienteJPARepository.findById(cuentaBancaria.getDniCliente())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con DNI: " + cuentaBancaria.getDniCliente()));

        CuentaBancariaEntity entity = new CuentaBancariaEntity();
        entity.setId(cuentaBancaria.getId());
        entity.setTipoCuenta(cuentaBancaria.getTipoCuenta());
        entity.setTotal(cuentaBancaria.getTotal());
        entity.setCliente(clienteEntity);

        return toDomain(cuentaJPARepository.save(entity));
    }


    private CuentaBancaria toDomain(CuentaBancariaEntity entity){
        return new CuentaBancaria(
                entity.getId(),
                entity.getCliente().getDni(),
                entity.getTotal(),
                entity.getTipoCuenta()
        );
    }


}
