/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.sistemalogin;

/**
 *
 * @author josue
 */
import java.util.ArrayList;
public class Login {
    private ArrayList<Usuario> usuarios;

    public Login() {
        usuarios = new ArrayList<>();
    }

    public void registrarUsuario(String nombre, String contraseña) {
        usuarios.add(new Usuario(nombre, contraseña));
    }

    public boolean iniciarSesion(String nombre, String intentoContraseña) {
        for (Usuario u : usuarios) {
            if (u.getNombreUsuario().equals(nombre)) {
                return u.validarContraseña(intentoContraseña);
            }
        }
        return false;
    }

}
