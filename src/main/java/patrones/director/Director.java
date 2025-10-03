package patrones.director;

import patrones.builder.MenuBuilder;
import patrones.composite.Plato;
import patrones.composite.SeccionMenu;

// El Director
public class Director {
    
    // Prototypes base para ser clonados por el Builder
    private final Plato pBaseHamb = new Plato("Hamburguesa Clásica", 12.0);
    private final Plato pBaseSopa = new Plato("Sopa del Dia", 5.0);
    private final Plato pBasePostre = new Plato("Mousse de Chocolate", 6.5);
    private final Plato pBaseCurry = new Plato("Curry de Pollo", 16.0);
    private final Plato pBaseEnsalada = new Plato("Ensalada César", 10.0);

    // Método de construcción 1: Menú Degustación
    public SeccionMenu construirMenuDegustacion(MenuBuilder builder) {
        builder.iniciarNuevoMenu("Menu Degustación Exclusivo");
        
        builder.agregarSeccion("Entrada Gourmet");
        builder.agregarPlato(pBaseSopa, "Entrada Gourmet"); 
        
        builder.agregarSeccion("Fondo Principal");
        builder.agregarPlato(pBaseCurry, "Fondo Principal"); 
        
        builder.agregarSeccion("Postre");
        builder.agregarPlato(pBasePostre, "Postre"); 
        
        return builder.obtenerMenu();
    }
    
    // Método de construcción 2: Menú Infantil
    public SeccionMenu construirMenuInfantil(MenuBuilder builder) {
        builder.iniciarNuevoMenu("Menu Infantil");
        
        builder.agregarSeccion("Plato unico");
        // Usamos el prototipo de Hamburguesa, aunque el Builder lo ajustaría internamente
        builder.agregarPlato(pBaseHamb, "Plato unico");
        
        return builder.obtenerMenu();
    }
    
    // Método de construcción 3: Menú Vegetariano (Nuevo ejemplo)
    public SeccionMenu construirMenuVegetariano(MenuBuilder builder) {
        builder.iniciarNuevoMenu("Menu Vegetariano");
        
        builder.agregarSeccion("Entradas Veggie");
        builder.agregarPlato(pBaseEnsalada, "Entradas Veggie"); // Clonado
        
        builder.agregarSeccion("Platos Fuertes");
        // Asumiendo que tenemos un prototipo base vegetariano, o se ajusta el Curry
        builder.agregarPlato(pBaseCurry, "Platos Fuertes"); 
        
        return builder.obtenerMenu();
    }
    
    // Método de construcción 4: Menú Ejecutivo
    public SeccionMenu construirMenuEjecutivo(MenuBuilder builder) {
        builder.iniciarNuevoMenu("Menú Ejecutivo Rápido");
        
        builder.agregarSeccion("Plato Principal");
        builder.agregarPlato(pBaseCurry, "Plato Principal");
        
        // No tiene postre ni entrada, mostrando una secuencia de construcción simplificada
        return builder.obtenerMenu();
    }
    
    // Método de construcción 5: Menú Personalizado (Solo estructura)
    // El director configura las secciones base, el cliente las puebla después si quiere
    public SeccionMenu construirMenuPersonalizado(MenuBuilder builder, String nombreMenu, String[] secciones) {
        builder.iniciarNuevoMenu(nombreMenu);
        for(String seccion : secciones) {
            builder.agregarSeccion(seccion);
        }
        return builder.obtenerMenu();
    }
}