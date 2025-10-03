package patrones.composite;

// La interfaz común para Composite y Prototype
public interface MenuItem extends Cloneable {
    String obtenerNombre();
    double obtenerPrecio();
    void mostrarDetalles(int nivel); // versión vieja (puede quedarse si la quieres en consola)
    
    String obtenerDetalles(int nivel); // ✅ nueva versión en String
    
    MenuItem clonar(); 
}
