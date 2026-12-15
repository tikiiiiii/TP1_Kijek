/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej8;

/**
 *
 * @author tiago
 */
import java.util.Scanner;

public class main8 
{
    public static void main(String[] args) {

        Scanner teclado = new Scanner(System.in);

        int n, num;
        int mayor, menor;
        int suma = 0;

        System.out.print("ingrese la cantidad de numeros: ");
        n = teclado.nextInt();

        System.out.print("ingrese un numero: ");
        num = teclado.nextInt();

        mayor = num;
        menor = num;

        for (int i = 2; i <= n; i++) {

            System.out.print("ingrese un numero: ");
            num = teclado.nextInt();

            if (num > mayor) {
                mayor = num;
            }

            if (num < menor) {
                menor = num;
            }
        }

        for (int i = menor + 1; i < mayor; i++) {
            suma = suma + i;
        }

        System.out.println("la suma es: " + suma);
    }
}


