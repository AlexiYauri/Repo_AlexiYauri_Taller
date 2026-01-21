
package Estructuras_Selectivas;

import java.util.Scanner;

/**
 *
 * @author Usuario iTC
 */
public class IfDoble {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int nota;
        System.out.println("Ingrese la nota: ");
        nota = tcl.nextInt();
        if (nota < 0 || nota > 100){
            System.out.println("Nota invalida");
        return;
        }
        if (nota >= 70)
            System.out.println("Aprobado");
        else
            System.out.println("Reprobado");
    }
}
