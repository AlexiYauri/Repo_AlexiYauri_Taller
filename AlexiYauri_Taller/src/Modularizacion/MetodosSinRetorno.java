
package Modularizacion;

import java.util.Scanner;

/**
 *
 * @author Usuario iTC
 */
public class MetodosSinRetorno {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int opcion;
        do {            
            System.out.println("   MENU   ");
            System.out.println("1: Saludo");
            System.out.println("2: Tabla de un número (1..12)");
            System.out.println("3: Salir");
            System.out.println("Elige una opcion");
            opcion = tcl.nextInt();
            switch (opcion) {
                case 1:
                    mostrarSaludo();
                    break;
                case 2:
                    mostrarTabla(tcl);
                    break;
                case 3:
                    System.out.println("Saliento del menu");
                    break;
                default:
                    System.out.println("Opcion incorrecta");
            }
            
        } while (opcion != 3);
        
    }
    public static void mostrarSaludo (){
        System.out.println("Hola como estas?");
    }
    public static void mostrarTabla (Scanner tcl){
        int num;
        System.out.println("Ingrese un numero: ");
        num = tcl.nextInt();
        System.out.println("Tabla del "+num);
        for (int i = 1; i <= 12; i++) {
            System.out.println(num+" * "+i+" = "+(num * i));
        }
    }
}
