
package Estructuras_Selectivas;

import java.util.Scanner;

/**
 *
 * @author Usuario iTC
 */
public class SwitchCase {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int opcion;
        double num1, num2, respuesta = 0;
        System.out.println("Ingrese un numero: ");
        System.out.println("1: Sumar");
        System.out.println("2: Restar");
        System.out.println("3: Multiplicar");
        System.out.println("4: Dividir");
        opcion = tcl.nextInt();
        System.out.print("Ingrese el primer numero: ");
        num1 = tcl.nextDouble();
        System.out.println("Ingrese el segundo numero: ");
        num2 = tcl.nextDouble();
        switch (opcion) {
            case 1:
                respuesta = num1 + num2;
                break;
            case 2:
                respuesta = num1 - num2;
                break;
            case 3:
                respuesta = num1 * num2;
                break;
            case 4:
                if (num2 == 0){
                    System.out.println("No se puede dividir para cero");
                return;
                }
                else
                    respuesta = num1 / num2;
                break;
            default:
                System.out.println("Numero incorrecto");
        }
        System.out.println("La respuesta es: "+respuesta);
    }
}
