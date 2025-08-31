/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3.command;

import com.mycompany.exp1_s3.model.Carrito;
import com.mycompany.exp1_s3.model.Producto;

/**
 *
 * @author luisr
 */
public class AgregarProductoCommand implements Command {

    private final Carrito carrito;
    private final Producto producto;

    public AgregarProductoCommand(Carrito carrito, Producto producto) {
        this.carrito = carrito;
        this.producto = producto;
    }

    @Override
    public void ejecutar() {
        carrito.agregarProducto(producto);
        System.out.println(producto.getNombre() + " agregado al carrito.");
    }
    
    
}
