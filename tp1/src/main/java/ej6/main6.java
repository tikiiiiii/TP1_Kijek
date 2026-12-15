/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej6;

/**
 *
 * @author tiago
 */
import java.util.Scanner;

public class main6 
{
    public static void main(String[] args)
    {
        Scanner teclado = new Scanner(System.in);

        int num1, num2;
        int suma = 0;

        System.out.println("ingrese el primer numero positivo:");
        num1 = teclado.nextInt();

        System.out.println("ingrese el segundo numero positivo:");
        num2 = teclado.nextInt();

        if (num1 <= 0 || num2 <= 0)
        {
            System.out.println("los numeros deben ser positivos");
        }
        else
        {
            for (int i = num1; i <= num2; i++)
            {
                if (i % 5 == 0)
                {
                    suma = suma + i;
                }
            }

            System.out.println("la suma de los multiplos de 5 es: " + suma);
        }
    }
}
