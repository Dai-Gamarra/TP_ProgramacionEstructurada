/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp;
import java.util.Scanner;
/**
 *
 * @author dai
 */
public class Ej5_SumaPares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int suma = 0, n;
        do {
            System.out.print("Ingrese un número (0 para terminar): ");
            n = sc.nextInt();
            if (n % 2 == 0) suma += n;
        } while (n != 0);
        System.out.println("La suma de los números pares es: " + suma);
    }
    
}
