/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej3;

/**
 *
 * @author tiago
 */

import java.util.Scanner;

public class main3 
{
    public static void main(String[] args)
    {
        Scanner teclado = new Scanner(System.in);

        int n;
        int factorial = 1;

        System.out.println("ingrese un numero entero mayor o igual a cero:");
        n = teclado.nextInt();

        if (n < 0)
        {
            System.out.println("el numero debe ser mayor o igual a cero");
        }
        else
        {
            for (int i = 1; i <= n; i++)
            {
                factorial = factorial * i;
            }

            System.out.println("el factorial de (" + n + ") es: " + factorial);
        }
    }
}
