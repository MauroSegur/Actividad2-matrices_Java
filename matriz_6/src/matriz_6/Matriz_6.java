/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matriz_6;
import javax.swing.JOptionPane;
/**
 *
 * @author henry
 */
public class Matriz_6 {

    /**
     * @param args the command line arguments
     */
public static void main(String[] args) {
        int[][] matriz = new int[4][4];
        int sumaTotal = 0;
        int mayor = Integer.MIN_VALUE; // valor mínimo inicial para comparar....esta linea me apoye de este ejercicio https://codegym.cc/groups/posts/integermax_value-in-java-with-examples

        // Llenar la matriz con datos ingresados por el usuario
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                String input = JOptionPane.showInputDialog(
                    "Ingrese el número para la posición [" + i + "][" + j + "]:"
                );
                matriz[i][j] = Integer.parseInt(input);

                // Acumulamos la suma
                sumaTotal += matriz[i][j];

                // Verificamos el mayor
                if (matriz[i][j] > mayor) {
                    mayor = matriz[i][j];
                }
            }
        }

        // Construir cadena para mostrar la matriz
        StringBuilder sb = new StringBuilder("Matriz 4x4 ingresada:\n"); //me apoye de chagpt
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                sb.append(matriz[i][j]).append("\t");
            }
            sb.append("\n");
        }

        // Mostrar resultados finales
        sb.append("\nSuma total de los elementos: ").append(sumaTotal); //ambas lineas me apoye de chagpt por el append
        sb.append("\nNúmero mayor encontrado: ").append(mayor);

        JOptionPane.showMessageDialog(null, sb.toString());
    }
}