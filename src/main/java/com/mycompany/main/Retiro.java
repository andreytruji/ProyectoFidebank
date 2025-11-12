package com.mycompany.main;

public class Retiro extends Transaccion {
    public Retiro(double monto) {
        super(monto);
    }

    @Override
    public String ejecutar(Cuenta cuenta) throws Exception {
        cuenta.retirar(monto);
        return "Retiro realizado por ₡" + monto;
    }
}
