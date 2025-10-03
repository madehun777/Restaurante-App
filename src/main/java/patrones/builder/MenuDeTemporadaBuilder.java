package patrones.builder;

import patrones.composite.Plato;
import patrones.composite.SeccionMenu;
import java.util.HashMap;
import java.util.Map;

// El Concrete Builder
public class MenuDeTemporadaBuilder implements MenuBuilder {
    private SeccionMenu menu; // El producto (Composite)
    private Map<String, SeccionMenu> secciones = new HashMap<>();

    @Override
    public void iniciarNuevoMenu(String nombre) {
        this.menu = new SeccionMenu(nombre);
        this.secciones.clear();
    }

    @Override
    public void agregarSeccion(String nombreSeccion) {
        SeccionMenu nuevaSeccion = new SeccionMenu(nombreSeccion);
        this.menu.agregarItem(nuevaSeccion);
        secciones.put(nombreSeccion, nuevaSeccion);
    }

    @Override
    public void agregarPlato(Plato platoPrototipo, String seccionNombre) {
        SeccionMenu seccion = secciones.get(seccionNombre);
        
        if (seccion != null) {
            // ***Punto clave: Uso del Prototype***
            Plato platoClonado = (Plato) platoPrototipo.clonar();
            
            // Lógica de Negocio (ej. Ajuste por temporada)
            if (platoClonado.obtenerNombre().contains("Sopa")) {
                platoClonado.setNombre("Sopa de Verano Fresca");
            }
            
            seccion.agregarItem(platoClonado);
        } else {
            System.err.println("Error del Builder: Sección '" + seccionNombre + "' no existe. Plato no agregado.");
        }
    }

    @Override
    public SeccionMenu obtenerMenu() {
        return this.menu;
    }
}
