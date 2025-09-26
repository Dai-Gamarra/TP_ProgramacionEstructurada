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
public class Ej3_Edades {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese su edad: ");
        int edad = sc.nextInt();
        String cat;
        if (edad < 12) cat = "Niño";
        else if (edad <= 17) cat = "Adolescente";
        else if (edad <= 59) cat = "Adulto";
        else cat = "Adulto mayor";
        System.out.println("Eres un " + cat + ".");
    }
    
}
