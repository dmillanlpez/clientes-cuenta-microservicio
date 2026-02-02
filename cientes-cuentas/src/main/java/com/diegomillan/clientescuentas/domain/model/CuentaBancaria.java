package com.diegomillan.clientescuentas.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CuentaBancaria {

    private Long id;
    private String dniCliente;
    private Double total;
    private String tipoCuenta;

}
