/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tema_3;

import java.util.Scanner;

/**
 *
 * @author Kirian Amador Guillén
 */
public class Media_Notas {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Calcular media."
                + "\nCuantas notas tiene?: ");
        int notas[] = new int [sc.nextInt()];
        int suma = 0;
        double media;
        for(int i = 0; i < notas.length; i++){
            System.out.println("Cual es la nota " + (i+1) + "?: ");
            notas[i] = sc.nextInt();
            suma += notas[i];
        }
        media = suma / (double)notas.length;
        String mensaje = String.format("La nota media es de: %.2f", media);
        System.out.println(mensaje + "\nLos numeros introducidos han sido: ");
        
        for (int i = 0; i < notas.length; i++) {
            System.out.println("Nota " + (i+1) + ": " + notas[i] + " ");
        }
    }
}
