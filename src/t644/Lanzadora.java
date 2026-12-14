package t644;

import java.util.Scanner;

public class Lanzadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        CuentaBancaria cuenta = new CuentaBancaria();
        CuentaPlazoFijo cuentaFijo = new CuentaPlazoFijo();
        String titular;
        do {
            System.out.println(
                    "Elige una opcion:\n1. Alta de cuenta bancaria\n2. Realizar un deposito en cuenta corriente\n3. Extraccion de dinero de la cuenta corriente\n4. Consulta de saldo de la cuenta corriente\n5. Consulta cuenta corrienta\n6. Ingresar deposito a plazo fijo\n7. Consultar cuenta del plazo fijo\n8. Consultar dos cuentas\n9. Eliminar deposito a plazo fijo\n10. Salir");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Introduce un titular");
                    titular = sc.next();
                    cuenta = new CuentaBancaria(titular);
                    cuentaFijo = new CuentaPlazoFijo(titular);
                    break;
                case 2:
                    System.out.println("Introduce un deposito");
                    double deposito = sc.nextDouble();
                    cuenta.depositar(deposito);
                    break;
                case 3:
                    System.out.println("Introduce una cantidad");
                    double cantidad = sc.nextDouble();
                    cuenta.retirar(cantidad);
                    break;
                case 4:
                    System.out.println("Saldo: " + cuenta.obtenerSaldo());
                    break;
                case 5:
                    System.out.println(cuenta);
                    break;
                case 6:
                    System.out.println("Ingresa una cantidad");
                    cantidad = sc.nextDouble();
                    cuentaFijo.ingresoDeposito(cantidad);
                    break;
                case 7:
                    System.out.println(cuentaFijo.consultarCantidadDepositada());
                    break;
                case 8:
                    System.out.println(cuenta);
                    System.out.println(cuentaFijo);
                    break;
                case 9:
                    cuentaFijo.eliminarDeposito();
                    break;

                default:
                    break;
            }
        } while (opcion != 10);
    }
}
