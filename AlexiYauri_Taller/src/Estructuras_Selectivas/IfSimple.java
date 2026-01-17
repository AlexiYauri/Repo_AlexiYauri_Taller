/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Estructuras_Selectivas;

import java.util.Scanner;

/**
 *
 * @author Usuario iTC
 */
public class IfSimple {
    public static void main(String[] args) {
        Scanner tcl = new Scanner(System.in);
        int edad;
        String estado = "";
        System.out.print("Ingrese su edad: ");
        edad = tcl.nextInt();
        if (edad >= 18)
            estado = "Acceso permitido";
        if (edad <= 0)
            estado = "Edad invalida";
        System.out.println(estado);
    }
}



