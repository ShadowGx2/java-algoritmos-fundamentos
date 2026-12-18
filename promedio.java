
import java.util.Scanner;

public class promedio {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int calif, calif2, calif3, calif4;
        int promedio;

        System.out.println("Ingresa la primer calificacion 1");
        calif = sc.nextInt();
        System.out.println("Ingresa la primer calificacion 2");
        calif2 = sc.nextInt();
        System.out.println("Ingresa la primer calificacion 3");
        calif3 = sc.nextInt();
        System.out.println("Ingresa la primer calificacion 4");
        calif4 = sc.nextInt();

        promedio = (calif + calif2 + calif3 + calif4) / 4;

        if (promedio >= 70) {
            System.out.println("El promedio es: " + promedio + " aprobado");
        } else {
            System.out.println("El promedio es: " + promedio + "No aprobado");
        }

    }
}
