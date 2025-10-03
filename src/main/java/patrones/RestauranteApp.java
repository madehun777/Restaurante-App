package patrones;

import patrones.builder.*;
import patrones.composite.MenuItem;
import patrones.director.Director;
import patrones.factory.*;
import patrones.bridge.*;

import java.util.Scanner;

public class RestauranteApp {
    public static void main(String[] args) {
        
        // --- Preguntar al usuario el modo de interacción ---
        Scanner sc = new Scanner(System.in);
        System.out.println("Seleccione modo de interaccion:");
        System.out.println("1. Consola");
        System.out.println("2. Grafico");
        System.out.print("Opcion: ");
        int modo = sc.nextInt();
        
        FabricaAbstracta fabrica = (modo == 1) ? new FabricaConsola() : new FabricaGrafica();
        Entrada entrada = fabrica.crearEntrada();
        Salida salida = fabrica.crearSalida();
        
        // --- Crear Builder/Director ---
        Director director = new Director();
        MenuBuilder builder = new MenuDeTemporadaBuilder();
        
        // Construir los 4 menús antes de mostrarlos
        MenuItem menuDegustacion = director.construirMenuDegustacion(builder);
        MenuItem menuVegetariano = director.construirMenuVegetariano(builder);
        MenuItem menuInfantil = director.construirMenuInfantil(builder);
        MenuItem menuEjecutivo = director.construirMenuEjecutivo(builder);
        
        // Mostrar los menús en una sola ventana / pantalla
        StringBuilder sb = new StringBuilder();
        sb.append("Bienvenido al Restaurante Virtual ️\n\n");
        sb.append("Seleccione un menú:\n");
        sb.append("1. Degustación - Precio: $").append(menuDegustacion.obtenerPrecio()).append("\n");
        sb.append("2. Vegetariano - Precio: $").append(menuVegetariano.obtenerPrecio()).append("\n");
        sb.append("3. Infantil    - Precio: $").append(menuInfantil.obtenerPrecio()).append("\n");
        sb.append("4. Ejecutivo   - Precio: $").append(menuEjecutivo.obtenerPrecio()).append("\n");
        
        String opcion = entrada.leer(sb.toString());
        MenuItem menuSeleccionado = null;

        switch(opcion) {
            case "1" -> menuSeleccionado = menuDegustacion;
            case "2" -> menuSeleccionado = menuVegetariano;
            case "3" -> menuSeleccionado = menuInfantil;
            case "4" -> menuSeleccionado = menuEjecutivo;
            default -> salida.mostrar("Opcion no valida");
        }

        if(menuSeleccionado != null) {
    salida.mostrar("\n--- Menú Seleccionado ---\n" + menuSeleccionado.obtenerDetalles(0));
        }
    }
}
