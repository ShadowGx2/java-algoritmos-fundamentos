
import java.util.Scanner;

public class operaciones {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcion;

        double pot, exponente, base, numeroB, raiz;

        System.out.println("Programa que muestra un menu para realizar diferentes operaciones");
        System.out.println("-----MENU--------");
        System.out.println("Selecciona la opcion deseada");
        System.out.println("1.- Elevar un numero a una potencia");
        System.out.println("2.- Obtener la raiz cuadrada de un numero");
        System.out.println("3,- Salir");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("Has seleccionado la opcion para elevar la potencia de un numero");
                System.out.println("Ingresa la base y potencia para calcularla");

                exponente = sc.nextDouble();
                base = sc.nextDouble();

                pot = Math.pow(base, exponente);

                System.out.println("El resultado de elevar a una potencia es: " + pot);
                break;

            case 2:
                System.out.println("Has seleccionado la opcion para sacar la raiz cuadrada de un numero");
                System.out.println("Ingresa un numero para calcular la raiz cuadrada");
                numeroB = sc.nextFloat();
                raiz = Math.sqrt(numeroB);

                System.out.println("El resultado de la raiz cuadrada es: " + raiz);

                break;

            case 3:

                System.out.println("Salir");
                break;

            default:
                System.out.println("Opcion no valida....");

        }

    }

}
