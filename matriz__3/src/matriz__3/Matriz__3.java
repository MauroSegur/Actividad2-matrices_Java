/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package matriz__3;
import javax.swing.JOptionPane; //* libreria que facilita la creacion de un cuadro de dialogo estandar que 
                //*solicita a los usuarios un valor o les informa sobre algo es decir una ventana emergente 

/**
 *
 * @author henry
 */
public class Matriz__3 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int[][] matriz = new int[3][3]; //se crea matriz bidimensional de 3x3
        
        //llenar la matriz con datos a rellenar 
        for(int i=0; i<3; i++){ //filas a recorrer
            for(int j=0; j<3;j++){//columnas a recorrer
                String input = JOptionPane.showInputDialog
                        ("ingrese el numero para la posicion ["+ i +"] ["+ j +"]: ");//se abre la ventana emergente para ingresar dato
                        matriz[i][j] = Integer.parseInt(input);//se convierte de string a entero 
                        
            }
        }
        // construir un string con la matriz en formato tabla 
        StringBuilder resultado = new StringBuilder ("Matriz: \n");// se construye un bjeto que permite ir construyendo un texto largo (lo consulte de chagpt)
       //se reconstruye de nuevo la matriz 
        for (int i=0; i<3; i++){
            for( int j=0; j<3; j++){
                resultado.append(matriz[i][j]).append("\t");//cada numero se agrega por dato de usuario ingresado
            }
            resultado.append("\n");//se agrega un salto de linea por dato ingresado (lo consulte de chagpt el append)
        }
              JOptionPane.showMessageDialog(null, resultado.toString());//se muestra la tabla de los datos ingresados
    }
}
