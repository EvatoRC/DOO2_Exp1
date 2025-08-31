/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3.model;

import java.time.LocalDateTime;
import java.util.List;

/**
 *
 * @author luisr
 */
public class Pedido {

    private final int numero;
    private final Usuario usuario;
    private final List<Producto> productos;
    private final double subtotal;
    private final double total;
    private final LocalDateTime fecha;

    public Pedido(int numero, Usuario usuario, List<Producto> productos, double subtotal, double total) {
        this.numero = numero;
        this.usuario = usuario;
        this.productos = productos;
        this.subtotal = subtotal;
        this.total = total;
        this.fecha = LocalDateTime.now();
    }

    public int getNumero() {
        return numero;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public double getSubtotal() {
        return subtotal;
    }

    public double getTotal() {
        return total;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }
    
}
