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
public class Factorial {
    public static int factorial(int num){
        int factorial = 1;
        
        for(int i = num;i > 0; i--){
            factorial *= i;
        }
        
        return factorial;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Vamos a calcular un factorial.\nIntroduce un numero positivo: ");
        int num = sc.nextInt();
        int resultado = factorial(num);
        System.out.println("El factorial de " + num + " es: " + resultado);
    }
}