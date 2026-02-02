package com.diegomillan.clientescuentas.application.service;

import com.diegomillan.clientescuentas.domain.model.Cliente;
import com.diegomillan.clientescuentas.domain.model.CuentaBancaria;
import com.diegomillan.clientescuentas.domain.port.ClienteRepositoryPort;
import com.diegomillan.clientescuentas.domain.port.CuentaRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CuentaService {

    private final ClienteRepositoryPort clienteRepository;
    private final CuentaRepositoryPort cuentaRepository;

    public Optional<CuentaBancaria> actualizarSaldo(Long idCuenta, double nuevoSaldo) {
        Optional<CuentaBancaria> cuentaOpt = cuentaRepository.findById(idCuenta);

        if (cuentaOpt.isEmpty()) {
            return Optional.empty();
        }
        CuentaBancaria cuenta = cuentaOpt.get();
        cuenta.setTotal(nuevoSaldo);

        return Optional.of(cuentaRepository.save(cuenta));
    }

    public CuentaBancaria crearCuenta(CuentaBancaria cuenta) {

        Cliente cliente = clienteRepository.findByDni(cuenta.getDniCliente())
                .orElseGet(() -> {
                    Cliente nuevo = new Cliente(
                            cuenta.getDniCliente(),
                            "Diego",
                            "Millán",
                            "",
                            LocalDate.of(1996, 10, 30)
                    );
                    return clienteRepository.save(nuevo);
                });

        CuentaBancaria nuevaCuenta = cuentaRepository.save(cuenta);

        List<CuentaBancaria> cuentas = cuentaRepository.findByDniCliente(cliente.getDni());
        cliente.setCuentas(cuentas);

        return nuevaCuenta;
    }

    public List<CuentaBancaria> obtenerCuentasPorDni(String dni) {
        return cuentaRepository.findByDniCliente(dni); }
}
