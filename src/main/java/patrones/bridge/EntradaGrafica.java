/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patrones.bridge;

/**
 *
 * @author manos
 */
import javax.swing.JOptionPane;

public class EntradaGrafica implements Entrada {
    @Override
    public String leer(String mensaje) {
        return JOptionPane.showInputDialog(mensaje);
    }
}
