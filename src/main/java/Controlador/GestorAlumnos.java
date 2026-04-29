/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package Controlador;

import Modelo.Alumno;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author neils
 */
public class GestorAlumnos {

    private final String JDBC_URL = "jdbc:mysql://localhost:3306";
    private final String JDBC_COMMU_OPT = "?useSSL=false&useTimezone=true&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private final String JDBC_USER = "root";
    private final String JDBC_PASSWORD = "";

    private final String JDBC_DDBB = "instituto";
    private final String JDBC_TABLE = "alumnos";
    private final String JDBC_DDBB_TABLE = JDBC_DDBB + "." + JDBC_TABLE;

    public GestorAlumnos() {
        try {
            Connection conn = connect();
            disconnect(conn);
        } catch (Exception e) {
            System.out.println("Error inicializando base de datos: " + e.getMessage());
        }
    }

    private Connection connect() throws SQLException {
        Connection conn = DriverManager.getConnection(JDBC_URL + JDBC_COMMU_OPT, JDBC_USER, JDBC_PASSWORD);
        createDB(conn);
        createTable(conn);
        return conn;
    }

    private void createDB(Connection conn) throws SQLException {
        String instruction = "create database if not exists " + JDBC_DDBB + ";";
        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(instruction);
        }
    }

    private void createTable(Connection conn) throws SQLException {
        String query = "create table if not exists " + JDBC_DDBB_TABLE + "("
                + "dni varchar(20) primary key, "
                + "nombre varchar(50), "
                + "apellido varchar(50), "
                + "edad int, "
                + "curso varchar(50));";
        try (Statement stmt = conn.createStatement()) {
            stmt.executeUpdate(query);
        }
    }

    private void disconnect(Connection conn) throws SQLException {
        if (conn != null) {
            conn.close();
        }
    }

    public boolean agregarAlumno(Alumno a) throws Exception {
        if (buscarPorDni(a.getDni()) != null) {
            return false; // Ya existe
        }

        Connection conn = null;
        PreparedStatement instruction = null;
        try {
            conn = connect();
            String sql = "INSERT INTO " + JDBC_DDBB_TABLE + " (dni, nombre, apellido, edad, curso) VALUES (?, ?, ?, ?, ?);";
            instruction = conn.prepareStatement(sql);
            instruction.setString(1, a.getDni());
            instruction.setString(2, a.getNombre());
            instruction.setString(3, a.getApellido());
            instruction.setInt(4, a.getEdad());
            instruction.setString(5, a.getCurso());
            
            int rows = instruction.executeUpdate();
            return rows > 0;
        } finally {
            if (instruction != null) instruction.close();
            disconnect(conn);
        }
    }

    public String obtenerTodosLosAlumnos() throws Exception {
        Connection conn = null;
        Statement instruction = null;
        ResultSet rs = null;
        StringBuilder sb = new StringBuilder();
        
        try {
            conn = connect();
            instruction = conn.createStatement();
            String sql = "SELECT * FROM " + JDBC_DDBB_TABLE + ";";
            rs = instruction.executeQuery(sql);
            
            boolean isEmpty = true;
            while (rs.next()) {
                isEmpty = false;
                String dni = rs.getString("dni");
                String nombre = rs.getString("nombre");
                String apellido = rs.getString("apellido");
                int edad = rs.getInt("edad");
                String curso = rs.getString("curso");
                
                sb.append(dni).append(";").append(nombre).append(";")
                  .append(apellido).append(";").append(edad).append(";")
                  .append(curso).append("\n");
            }
            
            if (isEmpty) {
                return "El registro está vacío o no existe aún.";
            }
            return sb.toString();
        } finally {
            if (rs != null) rs.close();
            if (instruction != null) instruction.close();
            disconnect(conn);
        }
    }

    public String buscarPorDni(String dni) throws Exception {
        Connection conn = null;
        PreparedStatement instruction = null;
        ResultSet rs = null;
        
        try {
            conn = connect();
            String sql = "SELECT * FROM " + JDBC_DDBB_TABLE + " WHERE dni = ?;";
            instruction = conn.prepareStatement(sql);
            instruction.setString(1, dni);
            rs = instruction.executeQuery();
            
            if (rs.next()) {
                String nombre = rs.getString("nombre");
                String apellido = rs.getString("apellido");
                int edad = rs.getInt("edad");
                String curso = rs.getString("curso");
                
                return dni + ";" + nombre + ";" + apellido + ";" + edad + ";" + curso;
            }
            return null;
        } finally {
            if (rs != null) rs.close();
            if (instruction != null) instruction.close();
            disconnect(conn);
        }
    }

    public boolean eliminarPorDni(String dni) throws Exception {
        Connection conn = null;
        PreparedStatement instruction = null;
        
        try {
            conn = connect();
            String sql = "DELETE FROM " + JDBC_DDBB_TABLE + " WHERE dni = ?;";
            instruction = conn.prepareStatement(sql);
            instruction.setString(1, dni);
            
            int rows = instruction.executeUpdate();
            return rows > 0;
        } finally {
            if (instruction != null) instruction.close();
            disconnect(conn);
        }
    }
}
