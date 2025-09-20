package repetition;

public class AulaEstruturaDeRepeticao02 {
    public static void main(String[] args) {
        // Imprima os numeros pares de 0 a 100
        for (int i = 0; i <= 100; i++) {
            if (i % 2 == 0) {
                System.out.println("Numero par: " + i);
            }
        }
        // Imprima os numeros impares de 0 a 100
        for (int i = 0; i <= 100; i++) {
            if (i % 2 != 0) {
                System.out.println("Numero impar: " + i);
            }
        }
        // Imprima os numeros de 0 a 100 pulando de 5 em 5
        for (int i = 0; i <= 100; i += 5) {
            System.out.println("Numero pulando de 5 em 5: " + i);
        }
        // while
        int count = 0;
        while (count <= 100) {
            if (count % 2 == 0) {
                System.out.println("Numero par w/ while: " + count);
            }
            count++;
        }
        // do while
        count = 0;
        do {
            if (count % 2 != 0) {
                System.out.println("Numero impar w/ do while: " + count);
            }
            count++;
        } while (count <= 100);
    }
}
