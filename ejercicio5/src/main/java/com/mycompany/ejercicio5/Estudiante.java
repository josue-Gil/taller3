/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejercicio5;

/**
 *
 * @author josue
 */
public class Estudiante {
    private String nombre;
    private String codigo;
    private curso curso;

    public Estudiante(String nombre, String codigo, curso curso) {
        this.nombre = nombre;
        this.codigo = codigo;
        this.curso = curso;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCodigo() {
        return codigo;
    }

    public curso getCurso() {
        return curso;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public void setCurso(curso curso) {
        this.curso = curso;
    }

    public String mostrarInformacion() {
        return "Nombre: " + nombre + ", Codigo: " + codigo + ", Curso: " + curso.mostrarCurso();
    }

    public boolean esCompanero(Estudiante otro) {
        return this.curso.getNombreCurso().equals(otro.getCurso().getNombreCurso());
    }
}
