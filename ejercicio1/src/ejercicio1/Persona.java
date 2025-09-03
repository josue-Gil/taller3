
package ejercicio1;


public class Persona {
    private String nombre;
    private int edad;
    private String correo;

    public Persona() {
        this.nombre = "";
        this.edad = 0;
        this.correo = "";

    }
    
    public Persona(String nombre, int edad, String correo) {
        this.nombre = nombre;
        this.edad = edad;
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public String getCorreo() {
        return correo;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public boolean esMayorDeEdad() {
        return edad >= 18;
    }

    public boolean correoValido() {
        return correo.contains("@");
    }

    public String mostrarDatosTexto() {
        return "Nombre: " + nombre + ", Edad: " + edad + ", Correo: " + correo;
    }

    public String mostrarDatosJSON() {
        if (correoValido() == false){
            return "{ nombre: " + nombre + ", edad: " + edad + ", correo: " + "correo no valido" + "\" }";
        }else{
            return "{ nombre: " + nombre + ", edad:" + edad + ", correo: " + correo + "\" }";
        }
        
    }
}
