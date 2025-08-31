/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3.view;

import com.mycompany.exp1_s3.model.Producto;
import java.util.List;

/**
 *
 * @author luisr
 */
public class ProductoView {

    public void mostrarCatalogo(List<Producto> productos) {
        System.out.println("\n=== CATÁLOGO ===");
        for (Producto p : productos) {
            System.out.println(p);
        }
        System.out.println("================\n");
        
    }
}
