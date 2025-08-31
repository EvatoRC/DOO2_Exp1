/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3.controller;

import com.mycompany.exp1_s3.command.*;

import com.mycompany.exp1_s3.model.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/**
 *
 * @author luisr
 */
public class PedidoController {
    private final AtomicInteger secuenciaPedido = new AtomicInteger(1000);
    private final Carrito carrito = new Carrito();

    public Carrito getCarrito() { return carrito; }

    public void agregarProducto(Producto p) {
        Invoker invoker = new Invoker();
        invoker.addCommand(new AgregarProductoCommand(carrito, p));
        invoker.executeCommands();
    }

    public void eliminarProducto(int idProducto) {
        Invoker invoker = new Invoker();
        invoker.addCommand(new EliminarProductoCommand(carrito, idProducto));
        invoker.executeCommands();
    }

    public double calcularSubtotal() {
        return carrito.calcularSubtotal();
    }

    public double aplicarDescuentos(boolean aplica10, boolean aplicaVIP) {
        Component componente = new BasePrecio(calcularSubtotal());
        if (aplica10) componente = new Descuento10Decorator(componente);
        if (aplicaVIP) componente = new DescuentoVIPDecorator(componente);
        return DiscountManager.getInstance().aplicarDescuento(componente);
    }

    public Pedido confirmarPedido(Usuario usuario, boolean aplica10, boolean aplicaVIP) {
        if (carrito.estaVacio()) throw new IllegalStateException("El carrito está vací­o.");
        double subtotal = calcularSubtotal();
        double total = aplicarDescuentos(aplica10, aplicaVIP);
        List<Producto> copia = new ArrayList<>(carrito.getProductos());
        Pedido pedido = new Pedido(secuenciaPedido.incrementAndGet(), usuario, copia, subtotal, total);
        carrito.limpiar();
        return pedido;
        
    }
    
    
}