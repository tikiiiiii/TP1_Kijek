/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej9;

/**
 *
 * @author tiago
 */
import java.util.Scanner;

public class main9 
{
    public static void main(String[] args) 
    {
        Scanner teclado = new Scanner(System.in);

        int radio;
        double diametro, circunferencia, area;

        System.out.print("ingrese el radio del circulo: ");
        radio = teclado.nextInt();

        diametro = 2 * radio;
        circunferencia = 2 * Math.PI * radio;
        area = Math.PI * (radio * radio);

        System.out.println("diametro: " + diametro);
        System.out.println("circunferencia: " + circunferencia);
        System.out.println("area: " + area);

    }
}

