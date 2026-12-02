/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Tema_3;

/**
 *
 * @author Kirian Amador Guillén
 */
public class Generador_Contraseña {
    public static String passwordVocales(int sizePassword){
        String vocales[] = {"a","e","i","o","u","A","E","I","O","U"};
        
        String acumulador = "";
        for (int i = 0; i < sizePassword; i++) {
            int indiceAleatorio = (int) (Math.random()*vocales.length) ;
            acumulador += vocales[indiceAleatorio] ;
        }
        return acumulador;
    }
    
    public static void main(String[] args) {
        String password = passwordVocales(5);
        System.out.println(password);
    }
}
