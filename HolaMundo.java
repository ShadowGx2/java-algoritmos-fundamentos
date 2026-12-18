
import java.util.Scanner;

public class HolaMundo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int edad, option;
        String nombre, comida;

        System.out.println("¡Bienvenido!");
        System.out.println("--- Selecciona una opción ---");
        System.out.println("1.- Saludo");
        System.out.println("2.- Imprime tus datos");
        System.out.println("3.- Imprime comida favorita");

        System.out.print("Selecciona una opción: ");
        option = sc.nextInt();
        sc.nextLine().trim(); // Consumir salto de línea pendiente

        switch (option) {

            case 1:
                System.out.println("Hola Mundo desde Sequoia");
                break;

            case 2:
                System.out.print("Ingresa tu nombre: ");
                nombre = sc.nextLine();

                System.out.print("Ingresa tu edad: ");
                edad = sc.nextInt();

                System.out.println("Imprimiendo los datos");
                System.out.println("Mi nombre es: " + nombre
                        + " y mi edad es: " + edad + " años");
                break;

            case 3:
                System.out.print("Ingresa tu comida favorita: ");
                comida = sc.nextLine();

                System.out.println("Tu comida favorita es: " + comida);
                break;

            default:
                System.out.println("Opción no válida");
        }

        sc.close();
    }
}
