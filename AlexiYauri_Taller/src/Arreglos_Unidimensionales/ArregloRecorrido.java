
package Arreglos_Unidimensionales;

import java.util.Scanner;

/**
 *
 * @author Usuario iTC
 */
public class ArregloRecorrido {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int n, par = 0, impar = 0;
        System.out.print("Ingrese el tamaño del arreglo: ");
        n = tcl.nextInt();
        int arreglo [] = new int [n];
        for (int i = 0; i < arreglo.length; i++) {
            System.out.println("Ingrese un numero: ");
            arreglo [i] = tcl.nextInt();
            if (arreglo [i] % 2 == 0)
                par += 1;
            else
                impar += 1;
        }
        System.out.println("Pares: "+par);
        System.out.println("Impares: "+impar);
    }
}
