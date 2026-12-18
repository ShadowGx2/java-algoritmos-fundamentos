
import java.util.Scanner;

public class openumeros {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numeroA;
        int numeroB;

        System.out.println("----Ingresa numeros----");
        System.out.println("Ingresa el primer numero");
        numeroA = sc.nextInt();
        System.out.println("Ingresa el segundo numero");
        numeroB = sc.nextInt();

        if (numeroA == numeroB) {
            int multi = numeroA * numeroB;
            System.out.println("Ambos numero son iguales por lo tanto el resultado de la multiplicacion es: " + multi);
        } else if (numeroA > numeroB) {
            int suma = numeroB + numeroA;
            System.out.println("El primer numero es mayor que el primero por lo tanto el resultado de la suma es: " + suma);
        } else {
            int resta = numeroB - numeroA;
            System.out.println("El segundo numero es mayor que el primero por lo tanto el resultado de la resta es: " + resta);
        }

    }
}
