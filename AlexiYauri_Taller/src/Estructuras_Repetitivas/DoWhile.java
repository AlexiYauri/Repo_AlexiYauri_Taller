
package Estructuras_Repetitivas;

import java.util.Scanner;

/**
 *
 * @author Usuario iTC
 */
public class DoWhile {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int num;
        do {            
            System.out.println("   MENU   ");
            System.out.println("1. Saludar");
            System.out.println("2. Mostrar fecha");
            System.out.println("0. Salir");
            System.out.println("Ingrese un numero: ");
            num = tcl.nextInt();
            switch (num) {
                case 1:
                    System.out.println("Hola como estas?");
                    break;
                case 2:
                    System.out.println("Funcion no implementada");
                    break;
                case 0:
                    System.out.println("Saliendo del menu");
                    break;    
                default:
                    System.out.println("Numero invalido inteta de nuevo");
            }
        } while (num!=0);
    }
}
