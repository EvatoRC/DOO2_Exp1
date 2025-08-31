/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author luisr
 */
public class Carrito {

    private final List<Producto> productos = new ArrayList<>();

    public void agregarProducto(Producto p) {
        if (p == null) {
            return;
        }
        productos.add(p);
    }

    public boolean eliminarProductoPorId(int id) {
        return productos.removeIf(p -> p.getId() == id);
    }

    public List<Producto> getProductos() {
        return Collections.unmodifiableList(productos);
    }

    public double calcularSubtotal() {
        return productos.stream().mapToDouble(Producto::getPrecio).sum();
    }

    public boolean estaVacio() {
        return productos.isEmpty();
    }

    public void limpiar() {
        productos.clear();
    }
    
    
}
