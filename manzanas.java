
import java.util.Scanner;

public class manzanas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double compraNeta, kilos, costoKilo, descuento, total;

        System.out.println("Programa que calcula la compra de manzanas");
        System.out.println("Ingresa el costo por kilogramo");
        costoKilo = sc.nextInt();
        System.out.println("Ingresa la cantidad de kilogramos comprados");
        kilos = sc.nextInt();

        total = costoKilo * kilos;

        if (kilos <= 2) {
            System.out.println("La compra no tiene ningun descuento");
            System.out.println("Total a pagar: $" + total);
        } else if (kilos > 2 && kilos <= 5) {
            descuento = (total * 0.10);
            compraNeta = total - descuento;
            System.out.println("La compra tiene un descuento del 10%");
            System.out.println("Total a pagar: $" + total);
            System.out.println("Descuento: $" + descuento);
            System.out.println("Solo paga: $" + compraNeta);

        } else if (kilos > 5 && kilos <= 10) {
            descuento = (total * 0.15);
            compraNeta = total - descuento;
            System.out.println("La compra tiene un descuento del 15%");
            System.out.println("Total a pagar: $" + total);
            System.out.println("Descuento: $" + descuento);
            System.out.println("Solo paga: $" + compraNeta);

        } else if (kilos > 10) {
            descuento = (total * 0.20);
            compraNeta = total - descuento;
            System.out.println("La compra tiene un descuento del 20%");
            System.out.println("Total a pagar: $" + total);
            System.out.println("Descuento: $" + descuento);
            System.out.println("Solo paga: $" + compraNeta);
        }

    }

}
