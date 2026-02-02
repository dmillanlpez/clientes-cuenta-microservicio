package com.diegomillan.clientescuentas.infrastructure.persistence.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "cuentas_bancarias")
@Data
public class CuentaBancariaEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "tipo_cuenta")
    private String tipoCuenta;
    private Double total;

    @ManyToOne
    @JoinColumn(name = "dni_cliente", nullable = false)
    private ClienteEntity cliente;

}
