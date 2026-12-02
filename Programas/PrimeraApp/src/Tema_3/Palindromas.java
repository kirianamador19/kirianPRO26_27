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
public class Palindromas {
    public static boolean esPalindromo(String texto){
        boolean valido = false;
        texto = texto.toLowerCase();
        String inverso = "";
        for(int i = texto.length() - 1; i >= 0; i--){
            inverso += texto.charAt(i);
        }
        
        if(texto.equals(inverso)){
            valido = true;
        }
        return valido;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Comprobar palabra palindroma."
                + "\nEscribe una palabra: ");
        String palabra = sc.nextLine();
        if(esPalindromo(palabra)){
            System.out.println("Es una palabra palindroma.");
        }else{
            System.out.println("No es una palabra palindroma.");
        }
        
    }
}