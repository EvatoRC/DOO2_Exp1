/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3.model;

/**
 *
 * @author luisr
 */
public class Descuento10Decorator extends Decorator {
    public Descuento10Decorator(Component componente) {
        super(componente);
    }

    @Override
    public double getPrecioFinal() {
        return Math.max(0, super.getPrecioFinal() * 0.90);
    }
    
}
