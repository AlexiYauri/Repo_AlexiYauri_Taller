
package Estructuras_Repetitivas;

import java.util.Scanner;

/**
 *
 * @author Usuario iTC
 */
public class ForBasico {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int num;
        System.out.print("Ingrese un numero: ");
        num = tcl.nextInt();
        if (num < 0){
            System.out.println("Numero invalido");
        return;
        }
        System.out.println("Tabla de "+num);
        for (int i = 1; i <= 12; i++) {
            System.out.println(num+" * "+i+" = "+(num * i));
        }
    }
}
