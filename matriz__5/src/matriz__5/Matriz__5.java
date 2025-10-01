/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matriz__5;

/**
 *
 * @author henry
 */
public class Matriz__5 {

    /**
     * @param args the command line arguments
     */
      public static void main(String[] args) {
        // se declara una matriz estática de 2x2 con los respectivos nombres 
        String[][] aprendiz = {
            {"Henry", "Miguel"},
            {"Sebastian", "Juan"}
        };

        System.out.println("Nombres con mas de 5 letras:");// se muestra la salida de los nombres

        // Recorrer la matriz y verificar longitud de cada nombre
        for (int i = 0; i <aprendiz.length; i++) { 
            for (int j = 0; j <aprendiz.length; j++) { //en los 2 for investigue de chagpt un metodo para recorrer longitud texto o letra "length"
                if (aprendiz[i][j].length() >= 5) {// pregunta si los nombres establecidos si son mayor igual
                    System.out.println(aprendiz[i][j]);//si cumple con la condicion los imprime 
                }
            }
        }
    }
}