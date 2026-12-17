package t647;

import java.util.Scanner;

public class Lanzadora {
    void main() {
        Scanner sc = new Scanner(System.in);
        String name = sc.next();
        Empleado empleado  = new Empleado(name);
        name = sc.next();
        Operario operario  = new Operario(name);
        name = sc.next();
        Oficial oficial  = new Oficial(name);
        name = sc.next();
        Tecnico tecnico  = new Tecnico(name);
        name = sc.next();
        Directivo directivo = new Directivo(name);
        System.out.println(empleado);
        System.out.println(operario);
        System.out.println(oficial);
        System.out.println(tecnico);
        System.out.println(directivo);
    }
}
