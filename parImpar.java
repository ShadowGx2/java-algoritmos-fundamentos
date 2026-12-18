
import java.util.*;

public class parImpar {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        float numero;

        System.out.println("Ingresa el numero ");
        numero = sc.nextInt();

        if (numero % 2 == 0) {

            System.out.println("El numero es Par");
        } else {

            System.out.println("El numero es impar");

        }

    }
}
