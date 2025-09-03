/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package ejercicio1;

/**
 *
 * @author josue
 */
import java.util.Scanner;

public class ClasePersona {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Solicitar datos al usuario
        System.out.print("Ingrese el nombre: ");
        String nombre = sc.nextLine();

        System.out.print("Ingrese la edad: ");
        int edad = sc.nextInt();
        sc.nextLine(); // Limpiar buffer

        System.out.print("Ingrese el correo: ");
        String correo = sc.nextLine();

        // Crear objeto Persona con los datos ingresados
        Persona usuario = new Persona(nombre, edad, correo);

        // Mostrar resultados
        System.out.println("\n--- Datos ingresados ---");
        System.out.println(usuario.mostrarDatosTexto());
        if(usuario.esMayorDeEdad() == false){
            System.out.println("Menor de edad ");
        }else{
            System.out.println("Mayor de edad ");
        }
        System.out.println("Correo valido? " + usuario.correoValido());
        System.out.println("Formato JSON: " + usuario.mostrarDatosJSON());

        sc.close();
    }
}

