/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package com.mycompany.ejercicio5;

/**
 *
 * @author josue
 */
import java.util.Scanner;
public class Estudiantecurso {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Datos del curso
        System.out.print("Ingrese el nombre del curso: ");
        String nombreCurso = sc.nextLine();
        System.out.print("Ingrese los créditos del curso: ");
        int creditos = sc.nextInt();
        sc.nextLine(); // Limpiar buffer

        curso cursoComun = new curso(nombreCurso, creditos);

        // Datos del primer estudiante
        System.out.print("Nombre del estudiante 1: ");
        String nombre1 = sc.nextLine();
        System.out.print("Codigo del estudiante 1: ");
        String codigo1 = sc.nextLine();

        Estudiante e1 = new Estudiante(nombre1, codigo1, cursoComun);

        // Datos del segundo estudiante
        System.out.print("Nombre del estudiante 2: ");
        String nombre2 = sc.nextLine();
        System.out.print("Codigo del estudiante 2: ");
        String codigo2 = sc.nextLine();

        Estudiante e2 = new Estudiante(nombre2, codigo2, cursoComun);

        // Mostrar información
        System.out.println("\n--- Información de los estudiantes ---");
        System.out.println(e1.mostrarInformacion());
        System.out.println(e2.mostrarInformacion());

        // Comparar si son compañeros
        if (e1.esCompanero(e2)) {
            System.out.println("Ambos estudiantes están en el mismo curso.");
        } else {
            System.out.println("Los estudiantes están en cursos diferentes.");
        }

        sc.close();

    }
    
}
