/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package ej1;

/**
 *
 * @author tiago
 */
import java.util.Scanner;

public class main 
{

    public static void main(String[] args) 
    {
        Scanner teclado = new Scanner(System.in);
        
        System.out.println("Hello World!");
        
        int num1, num2, num3, num_diferentes=1, suma=0;
        double promedio;
        
        System.out.println("escriba el primer numero");
        num1= teclado.nextInt();
        System.out.println("escriba el segundo numero");
        num2= teclado.nextInt();
        System.out.println("escriba el tercer numero");
        num3= teclado.nextInt();
        
        System.out.println("numero 1: "+num1);
        System.out.println("numero 2: "+num2);
        System.out.println("numero 3: "+num3);
        
        if(num1 != num2)
        {
            num_diferentes++;
        }
        
        if(num3 != num1 && num3 != num2)
        {
            num_diferentes++;
        }
        
        System.out.println("cant de valores numericos: (" +num_diferentes +")");
        
        suma = num1 + num2 + num3;
        System.out.println("suma de los numeros es: (" +suma +")");
        
        promedio = suma / 3.0;
        System.out.println("promedio de los numeros es: (" +promedio +")");
        
        int mayor = Math.max(num1, Math.max(num2, num3));
        int menor = Math.min(num1, Math.min(num2, num3));
        
        int cuenta = mayor * menor;
        System.out.println("el num mayor(" +mayor +") por el num menor(" +menor +") es: (" +cuenta +")");
        
        int ultimo = suma - mayor - menor;
        
        if(ultimo % 3 == 0)
        {
            System.out.println("el num restante (" +ultimo +") es divisible por 3");
        }
        else
        {
            System.out.println("el num restante (" +ultimo +") NO es divisible por 3");
        }
       
    }
}
