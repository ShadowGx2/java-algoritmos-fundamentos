import java.util.Scanner;

public class diaSemana {

public static void main (String args []){ 
    Scanner sc = new Scanner (System.in);

    System.out.println("Bienvenido al programa que muestra los dias de semana a partir de un numero");
    System.out.println("1.- Lunes");
    System.out.println("2.- Martes");
    System.out.println("3.- Miercoles");
    System.out.println("4.- Jueves");
    System.out.println("5.- Viernes");
    System.out.println("6.- Sabado");
    System.out.println("7.- domingo");
    int option = sc.nextInt();

switch (option) {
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
        System.out.println("Opciòn no valida");
}
    
 // Imprime: Miércoles
  sc.close();  
 }

 }