/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3.view;

/**
 *
 * @author luisr
 */
public class DescuentoView {

    public void mostrarOpcionesDescuento(boolean d10, boolean vip, double total) {
        System.out.println("Descuento 10%: " + (d10 ? "APLICADO" : "NO"));
        System.out.println("Descuento VIP: " + (vip ? "APLICADO" : "NO"));
        System.out.println("Total con descuentos: $" + String.format("%.0f", total));
    }
}
