/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.exp1_s3.controller;

import com.mycompany.exp1_s3.model.Usuario;

/**
 *
 * @author luisr
 */
public class UsuarioController {

    public Usuario crearUsuarioBasico(String nombre) {
        // Para la actividad: un usuario "temporal" con ID 1
        return new Usuario(1, nombre == null || nombre.isBlank() ? "Cliente" : nombre.trim());
        
        
    }
}
