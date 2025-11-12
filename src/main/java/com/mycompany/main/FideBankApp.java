package com.mycompany.main;

import javax.swing.JOptionPane;

public class FideBankApp {

    public static void main(String[] args) {
        Banco banco = new Banco();
        String pin = JOptionPane.showInputDialog("FIDEBANK\n\nIngrese su PIN:");

        Cliente cliente = banco.buscarCliente(pin);

        if (cliente == null) {
            JOptionPane.showMessageDialog(null, "PIN incorrecto. Acceso denegado.");
            return;
        }

        JOptionPane.showMessageDialog(null, 
                "Bienvenido " + cliente.getNombre() + "\nCuenta: " + cliente.getCuenta().getNumeroCuenta());

        int opcion = 0;

        while (opcion != 4) {
            try {
                String menu = JOptionPane.showInputDialog(
                        "FIDEBANK - MENÚ PRINCIPAL\n\n"
                        + "1. Consultar saldo\n"
                        + "2. Depositar dinero\n"
                        + "3. Retirar dinero\n"
                        + "4. Salir\n\n"
                        + "Seleccione una opción:"
                );

                if (menu == null) break;
                opcion = Integer.parseInt(menu);

                switch (opcion) {
                    case 1:
                        JOptionPane.showMessageDialog(null, 
                                "Saldo actual: ₡" + cliente.getCuenta().getSaldo());
                        break;
                    case 2:
                        double montoDep = Double.parseDouble(
                                JOptionPane.showInputDialog("Ingrese monto a depositar:"));
                        Deposito dep = new Deposito(montoDep);
                        JOptionPane.showMessageDialog(null, dep.ejecutar(cliente.getCuenta()));
                        break;
                    case 3:
                        double montoRet = Double.parseDouble(
                                JOptionPane.showInputDialog("Ingrese monto a retirar:"));
                        Retiro ret = new Retiro(montoRet);
                        JOptionPane.showMessageDialog(null, ret.ejecutar(cliente.getCuenta()));
                        break;
                    case 4:
                        JOptionPane.showMessageDialog(null, "Gracias por usar FIDEBANK.");
                        break;
                    default:
                        JOptionPane.showMessageDialog(null, "Opción no válida.");
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null, "Debe ingresar un número válido.");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
            }
        }
    }
}
