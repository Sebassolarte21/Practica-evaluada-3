/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package practica.evaluada.pkg3;

import javax.swing.JOptionPane;


/**
 * clase main
 */
public class PracticaEvaluada3 {
    public static void main(String[] args) {
        // Pedir cantidad de productos
        int N = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la cantidad de productos:"));
        String[] productos = new String[N];

        // Pedir nombres de productos
        for (int i = 0; i < N; i++) {
            productos[i] = JOptionPane.showInputDialog("Nombre del producto " + (i + 1) + ":");
        }

        // Crear tienda con ventas aleatorias
        VentasAbarrotes tienda = new VentasAbarrotes(productos);

        // Mostrar matriz de ventas
        JOptionPane.showMessageDialog(null, tienda.mostrarVentas());

        // Totales por producto
        int[] totales = tienda.calcularTotalesPorProducto();
        StringBuilder sbTotales = new StringBuilder("Totales por producto:\n");
        for (int j = 0; j < productos.length; j++) {
            sbTotales.append(productos[j]).append(": ").append(totales[j]).append("\n");
        }
        JOptionPane.showMessageDialog(null, sbTotales.toString());

        // Día con mayores ventas
        int diaMayor = tienda.diaConMasVentas();
        JOptionPane.showMessageDialog(null, "El día con mayores ventas fue " + tienda.getDia(diaMayor));

        // Producto más vendido
        int productoMayor = tienda.productoMasVendido();
        JOptionPane.showMessageDialog(null, "El producto más vendido fue " + tienda.getProducto(productoMayor));
    }
}
    
    

