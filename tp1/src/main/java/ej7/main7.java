/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej7;

/**
 *
 * @author tiago
 */
import java.util.Scanner;

public class main7 
{
    public static void main(String[] args)
    {
        Scanner teclado = new Scanner(System.in);

        int secreto = 7;
        int numero;

        System.out.println("adivina el numero secreto entre 1 y 10:");

        numero = teclado.nextInt();

        while (numero != secreto)
        {
            if (numero > secreto)
            {
                System.out.println("el numero secreto es menor");
            }
            else
            {
                System.out.println("el numero secreto es mayor");
            }

            System.out.println("intente nuevamente:");
            numero = teclado.nextInt();
        }

        System.out.println("adivinaste el numero secreto");

    }
}


