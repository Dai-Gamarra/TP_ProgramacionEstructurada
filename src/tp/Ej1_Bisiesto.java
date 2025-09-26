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
public class Ej1_Bisiesto {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese un año: ");
        int anio = sc.nextInt();
        boolean bisiesto = (anio % 400 == 0) || (anio % 4 == 0 && anio % 100 != 0);
        System.out.println("El año " + anio + (bisiesto ? " es" : " no es") + " bisiesto.");
    }
}
