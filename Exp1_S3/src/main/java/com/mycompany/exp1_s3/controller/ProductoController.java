/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3.controller;

import com.mycompany.exp1_s3.model.Producto;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 *
 * @author luisr
 */
public class ProductoController {
    private final List<Producto> catalogo = new ArrayList<>();

    public ProductoController() {
        // Catálogo de ejemplo
        catalogo.add(new Producto(1, "Polera",     "Ropa",     12000));
        catalogo.add(new Producto(2, "Pantalón",   "Ropa",     25000));
        catalogo.add(new Producto(3, "Chaleco",    "Ropa",     20000));
        catalogo.add(new Producto(4, "Chaqueta",   "Ropa",     50000));
        catalogo.add(new Producto(5, "Gorro",      "Accesorio", 8000));
    }

    public List<Producto> getCatalogo() {
        return Collections.unmodifiableList(catalogo);
    }
    
    

    public Producto buscarPorId(int id) {
        return catalogo.stream().filter(p -> p.getId() == id).findFirst().orElse(null);
    }
}