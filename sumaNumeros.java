
import java.util.Scanner;

public class sumaNumeros {
//Programa que suma N numeros.

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N, numero, suma = 0;

        System.out.println("Programa que suma N numeros");
        System.out.println("Ingresa la cantidad de numeros a sumar ");
        N = sc.nextInt();
        for (int i = 1; i <= N; i++) {
            System.out.println("Ingresa el numero: " + N);
            numero = sc.nextInt();
            suma = suma + numero;
        }

        System.out.println("La suma de los primeros numeros es: " + suma);

    }

}
