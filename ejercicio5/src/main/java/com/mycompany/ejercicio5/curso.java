
package com.mycompany.ejercicio5;

/**
 *
 * @author josue
 */
public class curso {
       private String nombreCurso;
    private int creditos;

    public curso() {
        this.nombreCurso = "";
        this.creditos = 0;
    }

    public curso(String nombreCurso, int creditos) {
        this.nombreCurso = nombreCurso;
        this.creditos = creditos;
    }

    public String getNombreCurso() {
        return nombreCurso;
    }

    public int getCreditos() {
        return creditos;
    }

    public void setNombreCurso(String nombreCurso) {
        this.nombreCurso = nombreCurso;
    }

    public void setCreditos(int creditos) {
        this.creditos = creditos;
    }

    public String mostrarCurso() {
        return nombreCurso + " (" + creditos + " creditos)";
    }

}
