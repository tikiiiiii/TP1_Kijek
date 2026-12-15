/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej4;

/**
 *
 * @author tiago
 */
import java.util.Scanner;

public class main4 
{
    public static void main(String[] args)
    {
        Scanner teclado = new Scanner(System.in);

        int n;

        System.out.println("ingrese un numero entero positivo:");
        n = teclado.nextInt();

        if (n <= 0)
        {
            System.out.println("el numero debe ser positivo");
        }
        else
        {
            System.out.println("los divisores de " + n + " son:");

            for (int i = 1; i <= n; i++)
            {
                if (n % i == 0)
                {
                    System.out.println(i);
                }
            }
        }   
    }
}
