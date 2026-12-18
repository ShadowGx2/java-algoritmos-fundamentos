
import java.util.Scanner;

public class tiempo {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int testA, testB, testC, tiempoA, tiempoB, tiempoC, tiempoTotal;
        int horas, minutos;

        //ingreso de la cantidad de examenes
        System.out.println("Ingresa la cantidad de examenes A");
        testA = sc.nextInt();
        System.out.println("Ingresa la cantidad de examenes B");
        testB = sc.nextInt();
        System.out.println("Ingresa la cantidad de examenes C");
        testC = sc.nextInt();

        //calculo de tiempo de examenes
        tiempoA = testA * 5;
        tiempoB = testB * 8;
        tiempoC = testC * 6;
        //calculo total de tiempo
        tiempoTotal = (tiempoA + tiempoB + tiempoC);
        //conversion de horas
        horas = tiempoTotal / 60;
        minutos = tiempoTotal % 60;
        //impresion de resultados
        System.out.println("Total de tiempo A " + tiempoA);
        System.out.println("Total de tiempo B " + tiempoB);
        System.out.println("Total de tiempo C " + tiempoC);
        System.out.println("Tiempo total de calificacione de los examenes es: " + horas + " horas " + minutos + " minutos");

    }

}
