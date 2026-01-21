
package Modularizacion;

import java.util.Scanner;

/**
 *
 * @author Usuario iTC
 */
public class PasoParametros {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int nota = leerNota(tcl);
        System.out.println("El estado del estudiante es: "+obtenerEstado(nota));
    }
    public static int leerNota (Scanner tcl){
        int notaL;
        System.out.print("Ingrese la nota: ");
        notaL = tcl.nextInt();
        if (notaL < 0 || notaL > 100){
            System.out.println("Nota invalida");
        }
        return notaL;
    }
    public static String obtenerEstado (int nota){
    return (nota >= 70) ? "Aprobado" : "Reprobado";
    }
}
