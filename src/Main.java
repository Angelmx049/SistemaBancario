import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el nombre del titular: ");
        String nombre = scanner.nextLine();

        System.out.print("Ingrese el saldo inicial: ");
        double saldoInicial = scanner.nextDouble();

        Cuenta cuenta = new Cuenta(nombre, saldoInicial);

        Deposito deposito = new Deposito();
        Retiro retiro = new Retiro();
        Consulta consulta = new Consulta();

        boolean salir = false;

        while (!salir) {
            System.out.println("\nSeleccione una opción:");
            System.out.println("1. Consultar saldo");
            System.out.println("2. Depositar");
            System.out.println("3. Retirar");
            System.out.println("4. Salir");

            int opcion = scanner.nextInt();

            switch (opcion) {
                case 1:
                    consulta.mostrarSaldo(cuenta);
                    break;
                case 2:
                    System.out.print("Ingrese la cantidad a depositar: ");
                    double montoDeposito = scanner.nextDouble();
                    deposito.realizarDeposito(cuenta, montoDeposito);
                    break;
                case 3:
                    System.out.print("Ingrese la cantidad a retirar: ");
                    double montoRetiro = scanner.nextDouble();
                    retiro.realizarRetiro(cuenta, montoRetiro);
                    break;
                case 4:
                    salir = true;
                    System.out.println("Gracias por usar el sistema bancario.");
                    break;
                default:
                    System.out.println("Opción inválida, intente de nuevo.");
            }
        }

        scanner.close();
    }
}

