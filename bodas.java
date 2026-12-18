
import java.util.Scanner;

public class bodas {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        System.out.println("Programa de bodas de plata");
        System.out.println("-------Menu-----------");
        System.out.println("Selecciona una opcion deseada");
        System.out.println("1. Bodas de Hojalata 10 años ");
        System.out.println("2. Bodas de Porcelana 20 años");
        System.out.println("3. Bodas de Perlas 30 años ");
        System.out.println("4. Bodas de Rubi 40 años");
        System.out.println("5. Bodas de Oro 50 años");
        System.out.println("6. Bodas de Diamante 60 años");
        opcion = sc.nextInt();

        switch (opcion) {
            case 1:
                System.out.println("1. Bodas de Hojalata 10 años ");
                break;
            case 2:
                System.out.println("2. Bodas de Porcelana 20 años");

                break;
            case 3:
                System.out.println("3. Bodas de Perlas 30 años ");

                break;
            case 4:
                System.out.println("4. Bodas de Rubi 40 años");

                break;
            case 5:
                System.out.println("5. Bodas de Oro 50 años");
                break;
            case 6:
                System.out.println("6. Bodas de Diamante 60 años");
                break;
            default:
                System.out.println("Opcion no valida");
        }

    }
}
