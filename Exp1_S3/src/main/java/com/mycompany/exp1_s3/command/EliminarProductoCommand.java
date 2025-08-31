/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3.command;

import com.mycompany.exp1_s3.model.Carrito;

/**
 *
 * @author luisr
 */
public class EliminarProductoCommand implements Command {

    private final Carrito carrito;
    private final int idProducto;

    public EliminarProductoCommand(Carrito carrito, int idProducto) {
        this.carrito = carrito;
        this.idProducto = idProducto;
    }

    @Override
    public void ejecutar() {
        boolean ok = carrito.eliminarProductoPorId(idProducto);
        if (ok) {
            System.out.println("Producto [" + idProducto + "] eliminado del carrito.");
        } else {
            System.out.println("No se encontró el producto [" + idProducto + "] en el carrito.");
        }
    }
    
}
