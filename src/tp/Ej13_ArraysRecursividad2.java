/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tp;

/**
 *
 * @author dai
 */
public class Ej13_ArraysRecursividad2 {
    static void imprimirRec(double[] arr, int i) {
        if (i == arr.length) return;          
        System.out.println("Precio: $" + arr[i]);
        imprimirRec(arr, i + 1);            
    }

    public static void main(String[] args) {
        double[] precios = {199.99, 299.5, 149.75, 399.0, 89.99};

        System.out.println("Precios originales:");
        imprimirRec(precios, 0);

       
        precios[2] = 129.99;

        System.out.println("\nPrecios modificados:");
        imprimirRec(precios, 0);
    }
    
}
