/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.exp1_s3;

import com.mycompany.exp1_s3.controller.*;

import com.mycompany.exp1_s3.model.Pedido;
import com.mycompany.exp1_s3.model.Producto;
import com.mycompany.exp1_s3.model.Usuario;
import com.mycompany.exp1_s3.view.*;

import java.util.Scanner;

/**
 *
 * @author luisr
 */
public class Exp1_S3 {
    
    
    private static int leerEntero(Scanner sc, String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            String linea = sc.nextLine();
            try {
                int val = Integer.parseInt(linea.trim());
                if (val < min || val > max) {
                    System.out.println("Ingrese un valor entre " + min + " y " + max + ".");
                } else {
                    return val;
                }
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida. Ingrese un número entero.");
            }
        }
    }
    private static boolean leerSiNo(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt + " (s/n): ");
            String s = sc.nextLine().trim().toLowerCase();
            if (s.equals("s")) return true;
            if (s.equals("n")) return false;
            System.out.println("Responda 's' o 'n'.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductoController productoController = new ProductoController();
        PedidoController pedidoController = new PedidoController();
        UsuarioController usuarioController = new UsuarioController();

        ProductoView productoView = new ProductoView();
        CarritoView carritoView = new CarritoView();
        DescuentoView descuentoView = new DescuentoView();

        System.out.println("==== Sistema de Pedidos ====");
        System.out.print("\nIngrese su nombre: ");
        String nombre = sc.nextLine();
        Usuario usuario = usuarioController.crearUsuarioBasico(nombre);

        boolean dscto10 = false;
        boolean dsctoVIP = false;

        while (true) {
            System.out.println("\nMenú:");
            System.out.println("1) Ver catálogo");
            System.out.println("2) Agregar producto al carrito");
            System.out.println("3) Eliminar producto del carrito");
            System.out.println("4) Ver carrito");
            System.out.println("5) Aplicar/quitar descuentos");
            System.out.println("6) Confirmar pedido");
            System.out.println("0) Salir");

            int opcion = leerEntero(sc, "Seleccione opción: ", 0, 6);

            switch (opcion) {
                case 1:
                    productoView.mostrarCatalogo(productoController.getCatalogo());
                    break;
                    
                case 2:
                    productoView.mostrarCatalogo(productoController.getCatalogo());
                    int idAgregar = leerEntero(sc, "\nIngrese ID de producto a agregar: ", 1, Integer.MAX_VALUE);
                    Producto p = productoController.buscarPorId(idAgregar);
                    if (p == null) {
                        System.out.println("Producto no encontrado.");
                    } else {
                        pedidoController.agregarProducto(p);
                    }
                    break;
                    
                case 3:
                    carritoView.mostrarCarrito(pedidoController.getCarrito());
                    int idEliminar = leerEntero(sc, "\nIngrese ID de producto a eliminar: ", 1, Integer.MAX_VALUE);
                    pedidoController.eliminarProducto(idEliminar);
                    break;
                    
                case 4:
                    carritoView.mostrarCarrito(pedidoController.getCarrito());
                    break;
                    
                case 5:
                    dscto10 = leerSiNo(sc, "\nAplicar 10% general?");
                    dsctoVIP = leerSiNo(sc, "Aplicar 15% VIP?");
                    double totalPrev = pedidoController.aplicarDescuentos(dscto10, dsctoVIP);
                    descuentoView.mostrarOpcionesDescuento(dscto10, dsctoVIP, totalPrev);
                    break;
                case 6:
                    
                    try {
                        double total = pedidoController.aplicarDescuentos(dscto10, dsctoVIP);
                        Pedido pedido = pedidoController.confirmarPedido(usuario, dscto10, dsctoVIP);
                        System.out.println("\n=== PEDIDO CONFIRMADO ===");
                        System.out.println("N° Pedido : " + pedido.getNumero());
                        System.out.println("Cliente   : " + pedido.getUsuario());
                        System.out.println("Items     : " + pedido.getProductos().size());
                        System.out.println("Subtotal  : $" + String.format("%.0f", pedido.getSubtotal()));
                        System.out.println("Total     : $" + String.format("%.0f", total));
                        System.out.println("=========================\n");
                    } catch (IllegalStateException ex) {
                        System.out.println("\nNo es posible confirmar: " + ex.getMessage());
                    }
                    break;
                    
                    
                case 0:
                    System.out.println("\nGracias por su compra!");
                    return;
                    
                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}