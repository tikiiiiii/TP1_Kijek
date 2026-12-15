/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej5;

/**
 *
 * @author tiago
 */
import java.util.Scanner;

public class main5
{
    public static void main(String[] args)
    {
        Scanner teclado = new Scanner(System.in);

        int n;

        System.out.println("ingrese un numero entero entre 1 y 10:");
        n = teclado.nextInt();

        if (n < 1 || n > 10)
        {
            System.out.println("el numero debe estar entre 1 y 10");
        }
        else
        {
            System.out.println("tabla del " + n);

            for (int i = 1; i <= 10; i++)
            {
                System.out.println(n + " x " + i + " = " + (n * i));
            }
        }
    }
}
