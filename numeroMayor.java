
import java.util.Scanner;

public class numeroMayor {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int numA;
        int numB;
        int numC;
        System.out.println("Programa de los 3 numeros que define cual es el mayor");
        System.out.println("Ingresa el primer valor");
        numA = sc.nextInt();
        System.out.println("Ingresa el segundo valor");
        numB = sc.nextInt();
        System.out.println("Ingresa el Tercer valor");
        numC = sc.nextInt();

        if (numA > numB && numA > numC) {
            System.out.println("EL primer numero es mayor que el segundo y tercero");
        } else if (numB > numA && numB > numC) {
            System.out.println("El segundo numero es mayor que el primero y el tercero");
        } else {
            System.out.println("El tercer numero es mayor que los dos anteriores");
        }

    }
}
