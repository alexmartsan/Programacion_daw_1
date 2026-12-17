package entornos;

import java.util.Random;

public class ej1 {
    void main() {
        Random random = new Random();
        for (int i = 0; i < 2; i++) {
            int num = random.nextInt(0,2);
            System.out.println(num);
        }
    }
}
