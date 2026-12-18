
import java.util.Scanner;

public class HolaMundo { //nombre de clase

    /*La sintaxis switch en Java evalúa una expresión (entero, char, String o enum)
y ejecuta el bloque case coincidente. Se estructura con switch(variable)
{ case valor: ... break; }. Utiliza break para salir y
 default para manejar casos no contemplados, evitando la "caída" (fallthrough) a otros casos. */
//ejemplo practico de uso del switch case para realizar un menu
    public static void main(String args[]) { //metodo main (La entrada de nuestro programa)
        Scanner sc = new Scanner(System.in);

        int edad, option;   //declarando variable de tipo entero
        String nombre, comida; //declarando variable de tipo String

        //muestra mensaje en forma de menu
        System.out.println("Bievenido!");
        System.out.println("---Selecciona cualquier opciòn para desplegar la informaciòn deseada--");
        System.out.println("1.- Saludo");
        System.out.println("2.- Imprime tus datos");
        System.out.println("3.- Imprime comida favorita");
        //Se elije una opciòn
        option = sc.nextInt();

        switch (option) {

            case 1:
                System.out.println("Hola Mundo desde Sequoia");
                break;

            case 2:
                System.out.println("Ingresa Tu nombre");
                nombre = sc.nextLine();
                System.out.println("Ingresa tu edad");
                edad = sc.nextInt();
                System.out.println("Imprimiendo los datos");
                System.out.println("Mi nombre es: " + nombre + " y mi edad es : " + edad + " años");
                break;

            case 3:
                System.out.println("Ingresa tu comida favorita");
                comida = sc.nextLine();
                System.out.println("Tu comida favorita es: " + comida);
                break;

            default:
                System.out.println("Opciòn no valida");
        }

        //System.out.println("Hola Mundo"); //Impresion
        //System.out.println("Ingresa tu nombre");  //imprimiendo en pantalla
        //nombre = sc.nextLine(); //obteniendo el dato de tipo String o cadena de texto
        // System.out.println("Ingresa tu edad");
        //edad = sc.nextInt();  //guardando la edad
        //System.out.println("Mi nombre es: " + nombre + " y mi edad es : " + edad + " años");
        sc.close();
    }

}
