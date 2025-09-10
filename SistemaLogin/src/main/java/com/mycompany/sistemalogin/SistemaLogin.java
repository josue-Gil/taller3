/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.sistemalogin;

/**
 *
 * @author josue
 */
import java.util.Scanner;
public class SistemaLogin {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Login sistema = new Login();

        System.out.println("--- Registro de usuario ---");
        System.out.print("Nombre de usuario: ");
        String nombre = sc.nextLine();
        System.out.print("Contraseña: ");
        String contraseña = sc.nextLine();

        sistema.registrarUsuario(nombre, contraseña);

        System.out.println("\n--- Inicio de sesión ---");
        System.out.print("Usuario: ");
        String intentoNombre = sc.nextLine();
        System.out.print("Contraseña: ");
        String intentoClave = sc.nextLine();

        if (sistema.iniciarSesion(intentoNombre, intentoClave)) {
            System.out.println("¡Inicio de sesión exitoso!");
        } else {
            System.out.println("Usuario o contraseña incorrectos.");
        }

        sc.close();

    }
}
