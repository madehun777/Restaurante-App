/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package patrones.factory;

/**
 *
 * @author manos
 */

import patrones.bridge.Entrada;
import patrones.bridge.Salida;

public interface FabricaAbstracta {
    Entrada crearEntrada();
    Salida crearSalida();
}
