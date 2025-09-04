public class Retiro {
    public void realizarRetiro(Cuenta cuenta, double cantidad) {
        if (cantidad > 0 && cantidad <= cuenta.getSaldo()) {
            double nuevoSaldo = cuenta.getSaldo() - cantidad;
            cuenta.setSaldo(nuevoSaldo);
            System.out.println("Retiro exitoso. Nuevo saldo: $" + nuevoSaldo);
        } else if (cantidad > cuenta.getSaldo()) {
            System.out.println("Fondos insuficientes.");
        } else {
            System.out.println("Cantidad inválida para retirar.");
        }
    }
}
