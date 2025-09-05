/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tiponumero1;

/**
 * @author juanse
 * Fecha de creación: viernes 05 de septiembre 2025
 * Requisito: Determine si un numero ingresado es positivo, negativo o cero.
 */
import javax.swing.JOptionPane;
public class TipoNumero1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // ENTRADA
        int numero;
        numero = Integer.parseInt(JOptionPane.showInputDialog("Ingrese un número"));

       // PROCESO Y SALIDA
       if (numero == 0) {
           JOptionPane.showMessageDialog(null, numero + " es cero.");
       } else if (numero > 0){
           JOptionPane.showMessageDialog(null, numero + " es positivo.");
       } else {
           JOptionPane.showMessageDialog(null, numero + " es negativo");
       }
    }
}
