/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3.model;

/**
 *
 * @author luisr
 */
// singleton responsable de aplicar los descuentos
public class DiscountManager {

    private static final DiscountManager INSTANCIA = new DiscountManager();

    private DiscountManager() {
    }

    public static DiscountManager getInstance() {
        return INSTANCIA;
    }

    // aplica la cadena decorada y retorna el precio final
    public double aplicarDescuento(Component componente) {
        return componente.getPrecioFinal();
    }
    
    
}
