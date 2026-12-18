
import java.util.Scanner;

public class conteo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int N = 0, positivos = 0, negativos = 0, neutros = 0, numero = 0, suma = 0;

        System.out.println("Bienvenido a conteo de numeros");
        System.out.println("Ingresa los numeros que quieres contar: ");
        N = sc.nextInt();
        for (int i = 1; i <= N; i++) {
            System.out.println("Ingresa el numero " + i + ":");
            numero = sc.nextInt();
            suma = suma + numero;
            if (numero == 0) {

                neutros++;

            } else if (numero <= 0) {
                negativos++;

            } else if (numero > 0) {
                positivos++;
            }

        }

        System.out.println("El conteo numeros neutros es: " + neutros);
        System.out.println("El conte de numeros positivos son: " + positivos);
        System.out.println("El conteo de numeros negativos son: " + negativos);
        System.out.println("La suma de los numeros es:" + suma);

    }

}
