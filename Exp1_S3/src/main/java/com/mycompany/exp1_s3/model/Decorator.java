/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3.model;

/**
 *
 * @author luisr
 */
public abstract class Decorator implements Component {

    protected final Component componente;

    protected Decorator(Component componente) {
        this.componente = componente;
    }

    @Override
    public double getPrecioFinal() {
        return componente.getPrecioFinal();
    }
}
