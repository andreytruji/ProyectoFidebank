package com.mycompany.main;

import java.util.ArrayList;

public class Banco {
    private ArrayList<Cliente> clientes;

    public Banco() {
        clientes = new ArrayList<>();
        // Cuentas de ejemplo
        clientes.add(new Cliente("Andrey Trujillo", "123456789", "1234", "1001", 150000));
        clientes.add(new Cliente("María López", "987654321", "5678", "1002", 80000));
    }

    public Cliente buscarCliente(String pin) {
        for (Cliente c : clientes) {
            if (c.getPin().equals(pin)) {
                return c;
            }
        }
        return null;
    }
}
