
package Arreglos_Bidimensionales;

import java.util.Scanner;

/**
 *
 * @author Usuario iTC
 */
public class MatrizCarga {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int f, c;
        System.out.print("Ingrese el numero de filas: ");
        f = tcl.nextInt();
        System.out.println("Ingrese el numero de columnas: ");
        c = tcl.nextInt();
        if (f <1 || f >10)
            System.out.println("Numero invalido");
        if (c <1 || c >10)
            System.out.println("Numero invalido");
        int matriz [][]= new int [f][c];
        for (int i = 0; i < f; i++) {
            for (int j = 0; j < c; j++) {
                System.out.println("Ingrese un numero: ");
                matriz [i][j] = tcl.nextInt();
            }
        }
        System.out.println("Matriz Cargada");
    }
}
