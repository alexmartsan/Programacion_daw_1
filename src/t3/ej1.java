package t3;

import java.util.Scanner;
public class ej1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Ingresa el precio del producto: ");
        float precio = sc.nextFloat();
        System.out.println("Ingresa la categoria de producto: ");
        char categoria = sc.next().charAt(0);
        if (categoria == 'A') {
            float precioFinal = precio*0.8f;
            System.out.print("Precio final: " + precioFinal);
        } else if (categoria=='B') {
            float precioFinal = precio*0.7f;
            System.out.print("Precio final: " + precioFinal);
        } else if (categoria=='C') {
            float precioFinal = precio*0.6f;
            System.out.print("Precio final: " + precioFinal);
        }
    }

}
