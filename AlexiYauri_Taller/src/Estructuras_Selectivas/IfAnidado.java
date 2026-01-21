
package Estructuras_Selectivas;

import java.util.Scanner;

/**
 *
 * @author Usuario iTC
 */
public class IfAnidado {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);   
        int nota;
        String clasificacion = "";
        System.out.println("Ingrese la nota: ");
        nota = tcl.nextInt();
        if (nota < 0 || nota > 100){
            System.out.println("Nota invalida");
        return;      
        }
        if (nota >= 90)
            clasificacion = "Excelente";
        else
            if (nota >= 70)
                clasificacion = "Bueno";
            else
                clasificacion = "En proceso";     
        System.out.println("La clasificacion es: "+clasificacion);
    }
}
