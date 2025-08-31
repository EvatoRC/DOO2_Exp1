/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3.view;

import com.mycompany.exp1_s3.model.Carrito;
import com.mycompany.exp1_s3.model.Producto;

/**
 *
 * @author luisr
 */
public class CarritoView {

    public void mostrarCarrito(Carrito carrito) {
        System.out.println("\n=== CARRITO ===");
        if (carrito.estaVacio()) {
            System.out.println("(vací­o)");
        } else {
            for (Producto p : carrito.getProductos()) {
                System.out.println(p);
            }
            System.out.println("Subtotal: $" + String.format("%.0f", carrito.calcularSubtotal()));
        }
        System.out.println("==============\n");
        
    }
}
