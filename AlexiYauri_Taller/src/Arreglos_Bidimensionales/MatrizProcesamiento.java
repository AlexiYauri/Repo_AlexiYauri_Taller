
package Arreglos_Bidimensionales;

import java.util.Scanner;

/**
 *
 * @author Usuario iTC
 */
public class MatrizProcesamiento {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int f, c, suma = 0;
        System.out.print("Ingrese el numero de filas: ");
        f = tcl.nextInt();
        System.out.print("Ingrese el numero de columnas: ");
        c = tcl.nextInt();
        int matriz [][] = new int [f][c];
        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print("Ingrese un numero: ");
                matriz [i][j]= tcl.nextInt();
            }
        }
        System.out.println("Suma de todos los elementos");
        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                suma += matriz [i][j];
            }
        }
        System.out.println("La suma de todos los elementos es: "+suma);
        if (f != c){
            System.out.println("Diagonal no aplica");
        return;
        }
        suma = 0;
        System.out.println("Suma de la diagonal principal");
        for (int i = 0; i < f; i++) {
            suma += matriz [i][i];
        }
        System.out.println("La suma de la diagonal principal es: "+suma);
    }
}
