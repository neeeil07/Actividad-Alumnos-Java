/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Controlador;

/**
 *
 * @author neils
 */
import Modelo.Alumno;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;

public class GestorAlumnos {

    private final String RUTA_ARCHIVO = "registro.txt";

    public boolean agregarAlumno(Alumno a) throws Exception {
        if (buscarPorDni(a.getDni()) != null) {
            return false;
        }

        BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA_ARCHIVO, true));
        bw.write(a.toFileString());
        bw.newLine();
        bw.close();
        return true;
    }

    public String obtenerTodosLosAlumnos() throws Exception {
        File archivo = new File(RUTA_ARCHIVO);
        if (!archivo.exists()) {
            return "El registro está vacío o no existe aún.";
        }

        BufferedReader br = new BufferedReader(new FileReader(archivo));
        StringBuilder sb = new StringBuilder();
        String linea;

        while ((linea = br.readLine()) != null) {
            sb.append(linea).append("\n");
        }
        br.close();
        return sb.toString();
    }

    public String buscarPorDni(String dni) throws Exception {
        File archivo = new File(RUTA_ARCHIVO);
        if (!archivo.exists()) {
            return null;
        }

        BufferedReader br = new BufferedReader(new FileReader(archivo));
        String linea;
        while ((linea = br.readLine()) != null) {
            if (linea.startsWith(dni + ";")) {
                br.close();
                return linea;
            }
        }
        br.close();
        return null;
    }

    public boolean eliminarPorDni(String dni) throws Exception {
        File archivoOriginal = new File(RUTA_ARCHIVO);
        File archivoTemp = new File("temp.txt");

        if (!archivoOriginal.exists()) {
            return false;
        }

        BufferedReader br = new BufferedReader(new FileReader(archivoOriginal));
        BufferedWriter bw = new BufferedWriter(new FileWriter(archivoTemp));
        String linea;
        boolean borrado = false;

        while ((linea = br.readLine()) != null) {
            if (!linea.startsWith(dni + ";")) {
                bw.write(linea);
                bw.newLine();
            } else {
                borrado = true;
            }
        }

        br.close();
        bw.close();

        if (archivoOriginal.delete()) {
            archivoTemp.renameTo(archivoOriginal);
        }
        return borrado;
    }
}
