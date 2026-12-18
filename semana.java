
import java.util.Scanner;

public class semana {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int opcion = 0;

        System.out.println("Programa dia de la semana");
        System.out.println("Menu para seleccionar dia de la semana");
        System.out.println(" 1. Lunes");
        System.out.println(" 2. Martes");
        System.out.println(" 3. Miercoles");
        System.out.println(" 4. Jueves");
        System.out.println(" 5. Viernes");
        System.out.println(" 6. Sabado");
        System.out.println(" 7. Domingo");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("Lunes");
                break;
            case 2:
                System.out.println("Martes");
                break;
            case 3:
                System.out.println("Miercoles");
                break;
            case 4:
                System.out.println("Jueves");
                break;

            case 5:
                System.out.println("Viernes");
                break;
            case 6:
                System.out.println("Sabado");
                break;
            case 7:
                System.out.println("Domingo");
                break;
            default:
                System.out.println("Opcion no valida");
                break;
        }

    }
}
