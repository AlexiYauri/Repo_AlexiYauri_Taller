
package Arreglos_Bidimensionales;

import java.util.Scanner;

/**
 *
 * @author Usuario iTC
 */
public class MatrizRecorrido {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int f,c;
        System.out.print("Ingrese el numero de filas: ");
        f = tcl.nextInt();
        System.out.print("Ingrese el numero de columnas: ");
        c = tcl.nextInt();
        int matriz [][]= new int [f][c];
        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print("Ingrese un numero: ");
                matriz [i][j] = tcl.nextInt();
            }
        }
        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(matriz [i][j]+"," );                
            }
            System.out.println(" ");
        }
        int suma;
        for (int i = 0; i < f; i++) {
            suma = 0;
            for (int j = 0; j < c; j++) {
                suma += matriz [i][j];
            }
            System.out.println("La suma de la fila "+(i+1)+" es: "+suma);
        }
    }
}
