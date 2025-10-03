package patrones.builder;

import patrones.composite.Plato;
import patrones.composite.SeccionMenu;

// La interfaz Builder
public interface MenuBuilder {
    void iniciarNuevoMenu(String nombre);
    void agregarSeccion(String nombreSeccion);
    void agregarPlato(Plato platoPrototipo, String seccionNombre);
    SeccionMenu obtenerMenu(); // Retorna el producto (Composite)
}