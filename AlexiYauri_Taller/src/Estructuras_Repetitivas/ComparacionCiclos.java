
package Estructuras_Repetitivas;

import java.util.Scanner;

/**
 *
 * @author Usuario iTC
 */
public class ComparacionCiclos {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int num, suma = 0, cnt = 1;
        System.out.print("Ingrese un numero: ");
        num = tcl.nextInt();
        if (num < 1){
            System.out.println("Numero incorrecto");
        return;
        }
        System.out.println("WHILE");
        while (cnt != num) {            
            suma += cnt;
            cnt += 1;
        }
        System.out.println("La suma es: "+suma);
        System.out.println("DO-WHILE");
        suma = 0;
        cnt = 1;
        do {            
            suma += cnt;
            cnt += 1;
        } while (cnt!=num);
        System.out.println("La suma es: "+suma);
        System.out.println("FOR");
        suma = 0;
        cnt = 1;
        for (int i = 1; i < num; i++) {
            suma += i;
        }
        System.out.println("La suma es: "+suma);
    }
}
