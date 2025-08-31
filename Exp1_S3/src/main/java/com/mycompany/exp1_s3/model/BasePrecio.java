/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.exp1_s3.model;

/**
 *
 * @author luisr
 */
public class BasePrecio implements Component {

    private final double precioBase;

    public BasePrecio(double precioBase) {
        if (precioBase < 0) {
            throw new IllegalArgumentException("El precio base no puede ser negativo");
        }
        this.precioBase = precioBase;
    }

    @Override
    public double getPrecioFinal() {
        return precioBase;
    }
    
}
