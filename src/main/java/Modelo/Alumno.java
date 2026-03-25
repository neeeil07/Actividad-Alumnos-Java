/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Modelo;

/**
 *
 * @author neils
 */
public class Alumno {

    private String nombre;
    private String apellido;
    private int edad;
    private String curso;
    private String dni;

    public Alumno(String nombre, String apellido, int edad, String curso, String dni) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.edad = edad;
        this.curso = curso;
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public int getEdad() {
        return edad;
    }

    public String getCurso() {
        return curso;
    }

    public String getDni() {
        return dni;
    }

    public String toFileString() {
        return dni + ";" + nombre + ";" + apellido + ";" + edad + ";" + curso;
    }
}
