/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package main.java;

/**
 *
 * @author User
 */
public class Main {

    /**
     * @param args the command line arguments
     */
    
    public static void main(String[] args) {
        Producto p1 = new Producto("P-01", "Cuaderno", 3.5, 20);
        Producto p2 = new Producto("P-02", "Calculadora", 15.0, 10);

        System.out.println(" OBJETOS VALIDOS ");
        p1.mostrarInformacion();
        p2.mostrarInformacion();

        System.out.println(" PRUEBA DATO INVALIDO EN SETTER ");
        try {
            p1.setPrecio(-5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado en setter: " + e.getMessage());
        }

        System.out.println(" PRUEBA DATO INVALIDO EN CONSTRUCTOR ");
        try {
            Producto p3 = new Producto("P-03", "Borrador", -1.0, 5);
            p3.mostrarInformacion();
        } catch (IllegalArgumentException e) {
            System.out.println("Error capturado en constructor: " + e.getMessage());
        }

        System.out.println(" ESTADO FINAL DE P1 ");
        p1.mostrarInformacion();
    }
}


