/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3.model;

/**
 *
 * @author luisr
 */
public class DescuentoVIPDecorator extends Decorator {

    public DescuentoVIPDecorator(Component componente) {
        super(componente);
    }

    @Override
    public double getPrecioFinal() {
        return Math.max(0, super.getPrecioFinal() * 0.85);
    }
    
}
