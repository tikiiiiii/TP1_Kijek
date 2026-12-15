/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej2;

/**
 *
 * @author tiago
 */

import java.util.Scanner;

public class main2 
{
    public static void main(String[] args) 
    {
        Scanner teclado = new Scanner(System.in);
        
        int anio;
        
        System.out.println("ingrese un anio:");
        anio = teclado.nextInt();
        
        if (anio % 400 == 0 || (anio % 4 == 0 && anio % 100 != 0))
        {
            System.out.println("el anio (" +anio +") es biciesto");
        }
        else
        {
            System.out.println("el anio (" +anio +") NO es biciesto");
        }
    }
}
