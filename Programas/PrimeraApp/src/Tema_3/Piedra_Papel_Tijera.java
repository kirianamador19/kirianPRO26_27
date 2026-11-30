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
public class Piedra_Papel_Tijera {
    public static int aleatorio(){
        int numero = (int) (Math.random() * 3) + 1;
        return numero;
    }
    
    public static String juego(int maquina, int usuario){
        String resultado;
        if(maquina == usuario){
            resultado = "Empate.";
        }else if(maquina == 1 && usuario == 2){
            resultado = "Ganaste!";
        }else if(maquina == 1){
            resultado = "Has perdido.";
        }else if(maquina == 2 && usuario == 3){
            resultado = "Ganaste!";
        }else if(maquina == 2){
            resultado = "Has perdido.";
        }else if(maquina == 3 && usuario == 1){
            resultado = "Ganaste!";
        }else{
            resultado = "Has perdido.";
        }
        return resultado;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        boolean jugar = true;
        int victorias = 0,derrotas = 0, empates = 0;
        while(jugar){
            System.out.println("-------------------------\n"
                             + "Piedra, Papel o Tijera\n"
                             + "-------------------------\n"
                             + "1. Piedra\n"
                             + "2. Papel\n"
                             + "3. Tijera\n"
                             + "-------------------------\n"
                             + "0 para finalizar");
            
            int opcion = sc.nextInt(); sc.nextLine();
            String resultado = "";
            switch(opcion){
                case 1: resultado = juego(aleatorio(), 1);break;
                case 2: resultado = juego(aleatorio(), 2);break;
                case 3: resultado = juego(aleatorio(), 3);break;
                default: jugar = false;
                
            }
            System.out.println(resultado);
            if(resultado == "Ganaste!"){
                victorias += 1;
            }else if(resultado == "Has perdido."){
                derrotas += 1;
            }else if(resultado == "Empate."){
                empates += 1;
            }
        }
        System.out.println("Gracias por jugar!");
        System.out.println("Victorias: " + victorias
                         + "\nDerrotas: " + derrotas
                         + "\nEmpates: " + empates);
    }
}
