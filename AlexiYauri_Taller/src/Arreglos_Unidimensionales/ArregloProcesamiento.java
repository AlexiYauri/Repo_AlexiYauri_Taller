
package Arreglos_Unidimensionales;
import java.util.Scanner;
/**
 *
 * @author Usuario iTC
 */
public class ArregloProcesamiento {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int n, mayor, menor;
        double promedio, suma =0;
        System.out.print("Ingrese el tamano del arreglo: ");
        n = tcl.nextInt();
        int arreglo [] = new int [n];
        if (n<1 || n > 50)
            System.out.println("Numero incorrecto");
        for (int i = 0; i < arreglo.length; i++) {
            System.out.print("Ingrese un numero: ");
            arreglo [i] = tcl.nextInt();
            suma += arreglo [i];
        }
        mayor = arreglo [0];
        menor = arreglo [0];
        promedio = suma / arreglo.length;
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo [i] > mayor)
                mayor = arreglo [i];
            if (arreglo [i] < menor)
                menor = arreglo [i];
        }
        System.out.println("El numero mayor es: "+mayor);
        System.out.println("El numero menor es: "+menor);
        System.out.println("El promedio del arreglo es: ");
        System.out.printf("%.2f\n",promedio);
    }
}
