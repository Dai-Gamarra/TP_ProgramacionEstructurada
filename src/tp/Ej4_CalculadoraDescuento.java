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
public class Ej4_CalculadoraDescuento {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el precio del producto: ");
        double precio = sc.nextDouble();
        System.out.print("Ingrese la categoría del producto (A, B o C): ");
        char cat = Character.toUpperCase(sc.next().charAt(0));

        double desc = 0.0;
        switch (cat) {
            case 'A': desc = 0.10; break;
            case 'B': desc = 0.15; break;
            case 'C': desc = 0.20; break;
            default:
                System.out.println("Categoría inválida. No se aplica descuento.");
        }
        System.out.println("Descuento aplicado: " + (desc * 100) + "%");
        System.out.println("Precio final: " + (precio * (1 - desc)));
    }
    
}
