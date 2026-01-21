/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Estructuras_Repetitivas;

import java.util.Scanner;

/**
 *
 * @author Usuario iTC
 */
public class WhileSimple {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        String contra = "alexi2007";
        String contra2 = "";
        int cnt = 0;
        while (!contra2.equalsIgnoreCase(contra)) {            
            System.out.println("Ingrese la contraseña: ");
            contra2 = tcl.next();
            cnt += 1;
            if (!contra2.equalsIgnoreCase(contra))
                System.out.println("Contrasena incorrecta, intenta de nuevo");
        }
        System.out.println("Acceso concedido en "+cnt+" intentos");
    }
}

