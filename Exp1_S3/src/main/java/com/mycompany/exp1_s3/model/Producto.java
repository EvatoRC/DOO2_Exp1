/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3.model;

import java.util.Objects;

/**
 *
 * @author luisr
 */
public class Producto {

    private final int id;
    private final String nombre;
    private final String categoria;
    private final double precio;

    public Producto(int id, String nombre, String categoria, double precio) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID de producto inválido");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre vací­o");
        }
        if (categoria == null || categoria.isBlank()) {
            throw new IllegalArgumentException("Categorí­a vací­a");
        }
        if (precio < 0) {
            throw new IllegalArgumentException("Precio no puede ser negativo");
        }
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.precio = precio;
    }

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCategoria() {
        return categoria;
    }

    public double getPrecio() {
        return precio;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nombre + " (" + categoria + ") - $" + String.format("%.0f", precio);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Producto)) {
            return false;
        }
        Producto p = (Producto) o;
        return id == p.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    
}
