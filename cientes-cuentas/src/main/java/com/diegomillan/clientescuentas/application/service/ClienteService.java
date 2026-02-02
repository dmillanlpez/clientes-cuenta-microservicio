package com.diegomillan.clientescuentas.application.service;

import com.diegomillan.clientescuentas.domain.model.Cliente;
import com.diegomillan.clientescuentas.domain.model.CuentaBancaria;
import com.diegomillan.clientescuentas.domain.port.ClienteRepositoryPort;
import com.diegomillan.clientescuentas.domain.port.CuentaRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.Period;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepositoryPort clienteRepository;
    private final CuentaRepositoryPort cuentaRepository;

    public Cliente crearCliente(Cliente cliente){
        return clienteRepository.save(cliente);
    }

    public List<Cliente> obtenerTodosConCuentas(){
        return clienteRepository.findAll().stream()
                .peek(cliente -> cliente.setCuentas(
                        cuentaRepository.findByDniCliente(cliente.getDni())
                ))
                .toList();
    }


    public List<Cliente> obtenerMayoresDeEdad(){
        return obtenerTodosConCuentas().stream()
                .filter(cliente -> {
                    LocalDate nacimiento = cliente.getFechaNacimiento();
                    return Period.between(nacimiento, LocalDate.now()).getYears() >= 18;
                })
                .collect(Collectors.toList());
    }


    public List<Cliente> obtenerConCuentasSuperiorA(double cantidad) {
        return obtenerTodosConCuentas().stream() .filter(cliente -> cliente.getCuentas().stream()
                .mapToDouble(CuentaBancaria::getTotal) .sum() > cantidad)
                .collect(Collectors.toList());
    }

    public Optional<Cliente> obtenerPorDni(String dni) {
        Optional<Cliente> clienteOpt = clienteRepository.findByDni(dni);
        clienteOpt.ifPresent(cliente -> {
            List<CuentaBancaria> cuentas = cuentaRepository.findByDniCliente(dni);
            cliente.setCuentas(cuentas);
        });
        return clienteOpt;
    }

}
