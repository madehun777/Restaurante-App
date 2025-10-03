/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package patrones.bridge;

/**
 *
 * @author manos
 */
import java.util.Scanner;

public class EntradaConsola implements Entrada {
    private Scanner scanner = new Scanner(System.in);

    @Override
    public String leer(String mensaje) {
        System.out.print(mensaje + ": ");
        return scanner.nextLine();
    }
}

