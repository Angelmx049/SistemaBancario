public class Deposito {
    public void realizarDeposito(Cuenta cuenta, double cantidad) {
        if (cantidad > 0) {
            double nuevoSaldo = cuenta.getSaldo() + cantidad;
            cuenta.setSaldo(nuevoSaldo);
            System.out.println("Depósito exitoso. Nuevo saldo: $" + nuevoSaldo);
        } else {
            System.out.println("Cantidad inválida para depositar.");
        }
    }
}
