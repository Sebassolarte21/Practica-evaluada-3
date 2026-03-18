/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practica.evaluada.pkg3;

import java.util.Random;

/**
 * clase de ventas
 */
public class VentasAbarrotes {
    private String[] productos;
    private int[][] ventas; // 7 días x N productos
    private String[] dias = {"Lunes","Martes","Miércoles","Jueves","Viernes","Sábado","Domingo"};

  
    public VentasAbarrotes(String[] productos) {
        this.productos = productos;
        this.ventas = new int[7][productos.length];
        generarVentasAleatorias();
    }

    private void generarVentasAleatorias() {
        Random rand = new Random();
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < productos.length; j++) {
                ventas[i][j] = rand.nextInt(10);
            }
        }
    }

    /** Calcula el total de ventas por producto */
    public int[] calcularTotalesPorProducto() {
        int[] totales = new int[productos.length];
        for (int j = 0; j < productos.length; j++) {
            for (int i = 0; i < 7; i++) {
                totales[j] += ventas[i][j];
            }
        }
        return totales;
    }

    /** devuelve el día con mayores ventas  */
    public int diaConMasVentas() {
        int diaMayor = 0;
        int maxVentas = 0;
        for (int i = 0; i < 7; i++) {
            int sumaDia = 0;
            for (int j = 0; j < productos.length; j++) {
                sumaDia += ventas[i][j];
            }
            if (sumaDia > maxVentas) {
                maxVentas = sumaDia;
                diaMayor = i;
            }
        }
        return diaMayor;
    }

    /** Encuentra el producto más vendido */
    public int productoMasVendido() {
        int[] totales = calcularTotalesPorProducto();
        int productoMayor = 0;
        int maxVentas = 0;
        for (int j = 0; j < productos.length; j++) {
            if (totales[j] > maxVentas) {
                maxVentas = totales[j];
                productoMayor = j;
            }
        }
        return productoMayor;
    }

    /** Devuelve la matriz de ventas como texto con formato */
    public String mostrarVentas() {
        StringBuilder sb = new StringBuilder();
        sb.append("Matriz de ventas semanales:\n");

        // Encabezado con productos
        sb.append(String.format("%-12s", "Día"));
        for (String p : productos) {
            sb.append(String.format("%-12s", p));
        }
        sb.append("\n");

        // Filas con días y ventas
        for (int i = 0; i < 7; i++) {
            sb.append(String.format("%-12s", dias[i]));
            for (int j = 0; j < productos.length; j++) {
                sb.append(String.format("%-12d", ventas[i][j]));
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    public String getDia(int i) {
        return dias[i];
    }

    public String getProducto(int j) {
        return productos[j];
    }
}