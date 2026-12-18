
import java.util.Scanner;

public class calif {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float promedio, calificacion, trabajoFinal, calificacionFinal;
        float porcentajeProm, porcentajeExamFinal, porcentajeTrabajoFinal;

        System.out.println("Ingresa el promedio");
        promedio = sc.nextFloat();
        System.out.println("Ingresa la calificacion del examen");
        calificacion = sc.nextFloat();
        System.out.println("Ingresa la calificacion del trabajo final");
        trabajoFinal = sc.nextFloat();

        porcentajeProm = (float) (promedio * 0.55);
        porcentajeExamFinal = (float) (calificacion * 0.30);
        porcentajeTrabajoFinal = (float) (trabajoFinal * 0.15);

        calificacionFinal = (porcentajeProm + porcentajeExamFinal + porcentajeTrabajoFinal);

        System.out.println("El promedio es: " + calificacionFinal);

    }
}
