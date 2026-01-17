
package Arreglos_Unidimensionales;

import java.util.Scanner;

/**
 *
 * @author Usuario iTC
 */
public class ArregloCarga {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int n;
        System.out.print("Ingrese un numero del 1 al 50: ");
        n = tcl.nextInt();
        if (n<1 && n > 50)
            System.out.println("Numero incorrecto");
        int arreglo [] = new int [n];
        for (int i = 0; i < n; i++) {
            System.out.println("Ingrese valores: ");
            arreglo [i] = tcl.nextInt();
        }
        System.out.println("Carga completa");
    }
}
