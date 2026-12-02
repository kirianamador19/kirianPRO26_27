/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tema_3;

/**
 *
 * @author Kirian Amador Guillén
 */
public class Combinatoria {
    public static int sumaPares(int[] numeros){
        int sumaPares = 0;
        for (int i = 0; i < numeros.length; i++) {
            if(numeros[i] %2 == 0){
                    sumaPares += numeros[i];
            }
        }
        return sumaPares;
    }
    
    public static void main(String[] args) {
        int miArray[] = new int[5];

        miArray[0] = 7;
        miArray[1] = 5;
        miArray[2] = 3;
        miArray[3] = 6;
        miArray [4] = 8;
        
        for (int i = 0; i < 5; i++) {
        System.out.println(sumaPares(miArray));
        }
    }
}
