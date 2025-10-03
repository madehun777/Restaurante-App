package patrones.composite;

import java.util.ArrayList;
import java.util.List;

// El compuesto (Composite del Composite y Concrete Prototype)
public class SeccionMenu implements MenuItem {
    private String nombre;
    private List<MenuItem> items = new ArrayList<>();

    public SeccionMenu(String nombre) {
        this.nombre = nombre;
    }

    public void agregarItem(MenuItem item) {
        items.add(item);
    }
    
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    @Override
    public String obtenerNombre() { return nombre; }

    @Override
    public double obtenerPrecio() {
        // Lógica recursiva: suma los precios de todos los hijos (Composite)
        return items.stream().mapToDouble(MenuItem::obtenerPrecio).sum();
    }

   @Override
public void mostrarDetalles(int nivel) {
    System.out.println( nombre + " (Total: $" + obtenerPrecio() + ")");
    for (MenuItem item : items) {
        item.mostrarDetalles(0); // sin jerarquía, todos al mismo nivel
    }
}


@Override
 public String obtenerDetalles(int nivel) {
    StringBuilder sb = new StringBuilder();
    sb.append(nombre)
      .append(" (Total: $").append(obtenerPrecio()).append(")\n");
    
    for (MenuItem item : items) {
        sb.append(item.obtenerDetalles(0)); // ya no usas jerarquía
    }
    return sb.toString();
}


    // Implementación del Prototype: ¡Clonación Profunda!
    @Override
    public MenuItem clonar() {
        try {
            SeccionMenu clon = (SeccionMenu) super.clone();
            clon.nombre = this.nombre;
            clon.items = new ArrayList<>(); 
            
            // Clonar recursivamente cada elemento hijo (Deep Copy)
            for (MenuItem item : this.items) {
                clon.items.add(item.clonar()); // Llama al clonar del hijo (Plato o SeccionMenu)
            }
            return clon;
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException("Clonación no soportada para SeccionMenu", e);
        }
    }
}