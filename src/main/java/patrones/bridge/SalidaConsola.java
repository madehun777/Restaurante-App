/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patrones.bridge;

/**
 *
 * @author manos
 */
public class SalidaConsola implements Salida {
    @Override
    public void mostrar(String mensaje) {
        System.out.println(mensaje);
    }
}
