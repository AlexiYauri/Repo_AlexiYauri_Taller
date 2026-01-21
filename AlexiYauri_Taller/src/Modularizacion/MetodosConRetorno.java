
package Modularizacion;

import java.util.Scanner;

/**
 *
 * @author Usuario iTC
 */
public class MetodosConRetorno {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        double num1, num2;
        System.out.print("Ingrese el primer numero: ");
        num1 = tcl.nextDouble();
        System.out.print("Ingrese el segundo numero: ");
        num2 = tcl.nextDouble();
        System.out.println("La suma es: "+sumar(num1, num2));
        System.out.println("La resta es: "+restar(num1, num2));
        System.out.println("La multiplicacion es: "+multiplicar(num1, num2));
        System.out.println("El mayor es: "+mayor(num1, num2));
    }
    public static double sumar (double num1, double num2){
        double suma = 0;
        suma = num1 + num2;
        return suma;
    }
    public static double restar (double num1, double num2){
        double resta = 0;
        resta = num1 - num2;
        return resta;
    }
    public static double multiplicar (double num1, double num2){
        double multi = 0;
        multi = num1 * num2;
        return multi;
    }
    public static double mayor (double num1, double num2){
        double nMayor = 0;
        if (num1 > num2)
            nMayor = num1;
        else
            nMayor = num2;
        return nMayor;
    }
}
