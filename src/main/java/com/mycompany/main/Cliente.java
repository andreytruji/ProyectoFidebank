package com.mycompany.main;

import java.io.Serializable;

public class Cliente implements Serializable {
    private String nombre;
    private String cedula;
    private String pin;
    private Cuenta cuenta;

    public Cliente(String nombre, String cedula, String pin, String numeroCuenta, double saldoInicial) {
        this.nombre = nombre;
        this.cedula = cedula;
        this.pin = pin;
        this.cuenta = new Cuenta(numeroCuenta, saldoInicial);
    }

    public String getNombre() {
        return nombre;
    }

    public String getPin() {
        return pin;
    }

    public Cuenta getCuenta() {
        return cuenta;
    }
}
