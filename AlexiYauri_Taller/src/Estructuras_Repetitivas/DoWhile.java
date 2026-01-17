
package Estructuras_Repetitivas;

import java.util.Scanner;

/**
 *
 * @author Usuario iTC
 */
public class DoWhile {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int num = 0;
        do {            
            System.out.println("1. Saludar");
            System.out.println("2. Funcionalidad no implementada");
            System.out.println("3. Salir");
            System.out.println("Ingrese un numero: ");
            num = tcl.nextInt();
        } while (num!=0);
        System.out.println("Opcion invalida");
    }
}
