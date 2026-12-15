/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ej10;

/**
 *
 * @author tiago
 */
import java.util.Scanner;

public class main10 
{
    public static void main(String[] args) 
    {   
        Scanner teclado = new Scanner(System.in);
        
        double horas, tarifa, sueldo;
        
        for (int i = 1; i <= 5; i++)
        {
            System.out.println("empleado " + i);

            System.out.print("ingrese las horas trabajadas: ");
            horas = teclado.nextDouble();

            System.out.print("ingrese la tarifa por hora: ");
            tarifa = teclado.nextDouble();

            if (horas <= 40) {
                sueldo = horas * tarifa;
            } else {
                sueldo = (40 * tarifa) + ((horas - 40) * tarifa * 1.5);
            }

            System.out.println("sueldo bruto: $" + sueldo);
            System.out.println("----------------------");
        }

    }
}
