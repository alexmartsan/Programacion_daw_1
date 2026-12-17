package t6472;

import java.util.Scanner;

public class Launcher {
    void main() {
        String matricula;
        String modelo;
        int potencia;
        int licencia;
        int plazas;
        Taxi taxi = new Taxi();
        Autobus autobus = new Autobus();
        Scanner sc = new Scanner(System.in);
        int opcion;
        do {
            System.out.println("Elige una opcion:" +
                    "\n1. Alta de Taxi." +
                    "\n2. Alta de Autobus." +
                    "\n3. Modifica Numero Licencia." +
                    "\n4. Modifica potencia (con una determinada matricula)" +
                    "\n5. Visualiza datos(taxi o autobus)" +
                    "\n6. Salir.");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("matricula");
                    matricula = sc.next();
                    System.out.println("modelo");
                    modelo = sc.next();
                    System.out.println("potencia");
                    potencia = sc.nextInt();
                    System.out.println("licencia");
                    licencia = sc.nextInt();
                    taxi = new Taxi(matricula, modelo, potencia, licencia);
                    break;
                case 2:
                    System.out.println("matricula");
                    matricula = sc.next();
                    System.out.println("modelo");
                    modelo = sc.next();
                    System.out.println("potencia");
                    potencia = sc.nextInt();
                    System.out.println("plazas");
                    plazas = sc.nextInt();
                    autobus = new Autobus(matricula, modelo, potencia, plazas);
                    break;
                case 3:
                    System.out.println("Nueva licencia");
                    licencia = sc.nextInt();
                    taxi.setNumeroLicencia(licencia);
                    break;
                case 4:
                    System.out.println("matricula");
                    matricula = sc.next();
                    System.out.println("Nueva potencia");
                    potencia = sc.nextInt();
                    if (matricula.equals(taxi.getMatricula())) {
                        taxi.setPotencia(potencia);
                    } else if (matricula.equals(autobus.getMatricula())) {
                        autobus.setPotencia(potencia);
                    }
                    break;
                case 5:
                    System.out.println("1.Taxi\n2.Autobus");
                    if (sc.nextInt() == 1) {
                        System.out.println(taxi);
                    } else if (sc.nextInt() == 2) {
                        System.out.println(autobus);
                    }
                    break;
                case 6:

                    break;

                default:
                    break;
            }
        } while (opcion != 6);
    }
}
