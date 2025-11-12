package com.mycompany.main;

public class Deposito extends Transaccion {
    public Deposito(double monto) {
        super(monto);
    }

    @Override
    public String ejecutar(Cuenta cuenta) {
        cuenta.depositar(monto);
        return "Depósito realizado por ₡" + monto;
    }
}
