/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patrones.factory;

/**
 *
 * @author manos
 */
 

import patrones.bridge.*;

public class FabricaGrafica implements FabricaAbstracta {
    @Override
    public Entrada crearEntrada() {
        return new EntradaGrafica();
    }

    @Override
    public Salida crearSalida() {
        return new SalidaGrafica();
    }
}


