/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej11;

/**
 *
 * @author tiago
 */
import java.util.Scanner;

public class main11
{
    public static void main(String[] args) 
    {
        Scanner teclado = new Scanner(System.in);

        int binario, digito;
        int decimal = 0;
        int potencia = 1;

        System.out.print("ingrese un numero binario: ");
        binario = teclado.nextInt();

        while (binario > 0) 
        {
            digito = binario % 10;

            decimal = decimal + digito * potencia;

            potencia = potencia * 2;

            binario = binario / 10;
        }

        System.out.println("el equivalente es: " + decimal);

    }
}

