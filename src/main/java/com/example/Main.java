package com.example;

import com.example.services.*;

public class Main {
    public static void main(String[] args) {
        ProductoService ps = new ProductoService();

        System.out.println("Productos > 65€:");
        ps.buscarPorPrecio(65).forEach(p -> System.out.println(p.getNombre()));

        System.out.println("Total productos: " + ps.contarProductos());

        System.out.println("Búsqueda 'ta':");
        ps.buscarPorNombre("ta").forEach(p -> System.out.println(p.getNombre()));
    }
}