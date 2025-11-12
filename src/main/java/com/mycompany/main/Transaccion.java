package com.mycompany.main;

import java.io.Serializable;
import java.util.Date;

public abstract class Transaccion implements Serializable {
    protected double monto;
    protected Date fecha;

    public Transaccion(double monto) {
        this.monto = monto;
        this.fecha = new Date();
    }

    public abstract String ejecutar(Cuenta cuenta) throws Exception;

    public String getDetalles() {
        return "Monto: ₡" + monto + "\nFecha: " + fecha;
    }
}
