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
        String contra = "alexi2008";
        int cnt = 0;
        while (!contra.equalsIgnoreCase("alexi2008")) {            
            System.out.println("Ingrese la contraseña: ");
            contra = tcl.next();
            cnt += 1;
        }
    }
}

