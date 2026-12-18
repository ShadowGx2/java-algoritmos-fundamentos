
import java.util.Scanner;

public class Descuento {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        float precio, descuento, precioDesc;

        System.out.println("Ingresa el precio de la compra total");
        precio = sc.nextFloat();
        //Calculo de descuento
        descuento = (float) (precio * 0.15);
        precioDesc = precio - descuento;

        System.out.println("Precio Total: $" + precio);
        System.out.println("Precio con el 15% de descuento: $" + precioDesc);

    }
}
