
import java.util.Scanner;

public class numeros {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numeroA;
        int numeroB;
        int numeroC;

        System.out.println("Numero mayor");
        System.out.println("Ingresa el primer numero");
        numeroA = sc.nextInt();
        System.out.println("Ingresa el segundo numero");
        numeroB = sc.nextInt();
        System.out.println("Ingresa el tercer numero");
        numeroC = sc.nextInt();

        if (numeroA > numeroB && numeroA > numeroC) {
            System.out.println("El numero mayor es: " + numeroA);
        } else if (numeroB > numeroA && numeroB > numeroC) {
            System.out.println("El numero mayor es: " + numeroB);
        } else {
            System.out.println("El numero mayor es: " + numeroC);
        }

    }
}
