/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3.model;

/**
 *
 * @author luisr
 */
public class Usuario {

    private final int id;
    private final String nombre;

    public Usuario(int id, String nombre) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID de usuario inválido");
        }
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Nombre vací­o");
        }
        this.id = id;
        this.nombre = nombre;
    }
    

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return "[" + id + "] " + nombre;
    }
    
    
}
