package t643;

import java.util.Scanner;

public class Lanzadora {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String nombre, apellidos;
        int id;
        System.out.println("Nombre profesor: ");
        nombre = sc.nextLine();
        System.out.println("Apellidos profesor: ");
        apellidos = sc.nextLine();
        System.out.println("Id profesor: ");
        id = sc.nextInt();
        Profesor profe = new Profesor(nombre, apellidos, id);
        System.out.println("El nombre del profesor es: " + profe.getNombre());
        System.out.println("Los apellidos del profesor son: " + profe.getApellidos());
        System.out.println("El identificador del profesor es: " + profe.getIdProfesor());


        System.out.println("Nombre alumno: ");
        String nombreAlumno = sc.next();
        System.out.println("Apellidos alumno: ");
        String apellidosAlumno = sc.next();
        System.out.println("Id alumno: ");
        id = sc.nextInt();
        System.out.println("Nota final: ");
        float notaFinal = sc.nextFloat();
        Alumno alumno = new Alumno(nombreAlumno, apellidosAlumno, id, notaFinal);
        System.out.println(alumno.toString());
    }
}
