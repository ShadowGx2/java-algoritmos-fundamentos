
import java.util.Scanner;

public class numerosParImpar {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N;
        System.out.println("Programa que imprime los 50 numeros pares e impares");

        System.out.println("Impresion de numeros pares");
        System.out.println("digital un numero");
        N = sc.nextInt();

        for (int i = 1; i <= N; i++) {

            if (i % 2 == 0) {

                System.out.println("Los numero pares son: " + i);

            }
        }

        for (int i = 1; i <= N; i++) {

            if (i % 2 != 0) {
                System.out.println("Los numero impares son:" + i);
            }
        }

    }
}
