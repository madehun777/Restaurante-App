package patrones.composite;

// La hoja (Leaf del Composite y Concrete Prototype)
public class Plato implements MenuItem {
    private String nombre;
    private double precio;
    
    public Plato(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    public void setNombre(String nombre) { this.nombre = nombre; }
    
    @Override
    public String obtenerNombre() { return nombre; }

    @Override
    public double obtenerPrecio() { return precio; }

   @Override
public void mostrarDetalles(int nivel) {
    System.out.println("  ".repeat(nivel)   + nombre + "  " + precio + ")");
}

@Override
public String obtenerDetalles(int nivel) {
    return "  ".repeat(nivel)  + nombre + " " + precio + ")\n";
}


    // Implementación del Prototype: Clonación Superficial/Profunda
    @Override
    public MenuItem clonar() {
        try {
            // El clon se marca para demostrar que no es el original
            Plato clon = (Plato) super.clone();
            clon.nombre = this.nombre; // Mantenemos el nombre original en el clon
            return clon;
        } catch (CloneNotSupportedException e) {
            // Esto no debería suceder si la clase implementa Cloneable
            throw new RuntimeException("Clonación no soportada para Plato", e);
        }
    }
}