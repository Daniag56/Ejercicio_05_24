import java.util.Scanner;

public class Ejercicio24 {
    public static void main(String[] args) throws Exception {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Introduzca un numero para crear las filas de la piramide");
            int altura = sc.nextInt();
            for (int i = 1; i <= altura; i++) {

                for (int j = 1; j <= altura - i; j++) {
                    System.out.print(" ");

                }
                for (int k = 1 ; k <= i; k++) {
                    System.out.print(k);
                }
                for (int k = i - 1; k >= 1; k--) {
                    System.out.print(k);
                }
                System.out.println();
            }
            sc.close();
        }
    }
}
