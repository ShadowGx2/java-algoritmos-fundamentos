
import java.util.Scanner;

public class descuento2 {

    static final double descuento = (float) 0.20;

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double precio;
        double precioFinal, precioDesc;

        System.out.println("Ingresa el monto de la compra total");
        precio = sc.nextDouble();

        precioFinal = (precio * descuento);
        precioDesc = Math.floor(precio - precioFinal);

        System.out.println("La compra excede a los $100 y tiene descuento un 20%");
        System.out.println("El precio total es: $" + precio);
        System.out.println("El precio con descuento es: $" + precioDesc);

    }
}
