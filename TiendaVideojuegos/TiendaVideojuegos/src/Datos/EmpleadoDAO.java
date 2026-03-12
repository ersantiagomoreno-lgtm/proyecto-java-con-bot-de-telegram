/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

import Modelos.Empleado;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
/**
 *
 * @author Santiago
 */
public class EmpleadoDAO {
    
    private Connection con;

    // Constructor que recibe la conexión
    public EmpleadoDAO(Connection con) {
        this.con = con;
    }
    
    // --- 1. REGISTRAR (Create) ---
    public boolean registrarEmpleado(Empleado emp) {
        String sql = "INSERT INTO Empleados (nombre, apellido, cargo) VALUES (?, ?, ?)";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getApellido());
            ps.setString(3, emp.getCargo());
            
            ps.executeUpdate();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error al registrar empleado: " + e.getMessage());
            return false;
        }
    }
    
    // --- 2. LISTAR (Read) ---
    public List<Empleado> listarEmpleados() {
        List<Empleado> lista = new ArrayList<>();
        String sql = "SELECT * FROM Empleados";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()) {
                Empleado emp = new Empleado();
                emp.setId_empleado(rs.getInt("id_empleado"));
                emp.setNombre(rs.getString("nombre"));
                emp.setApellido(rs.getString("apellido"));
                emp.setCargo(rs.getString("cargo"));
                
                lista.add(emp);
            }
            
        } catch (SQLException e) {
            System.out.println("Error al listar empleados: " + e.getMessage());
        }
        
        return lista;
    }
    
    // --- 3. ACTUALIZAR (Update) ---
    public boolean actualizarEmpleado(Empleado emp) {
        String sql = "UPDATE Empleados SET nombre = ?, apellido = ?, cargo = ? WHERE id_empleado = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, emp.getNombre());
            ps.setString(2, emp.getApellido());
            ps.setString(3, emp.getCargo());
            ps.setInt(4, emp.getId_empleado()); // ID para el WHERE
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al actualizar empleado: " + e.getMessage());
            return false;
        }
    }
    
    // --- 4. ELIMINAR (Delete) ---
    public boolean eliminarEmpleado(int idEmpleado) {
        String sql = "DELETE FROM Empleados WHERE id_empleado = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idEmpleado);
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0; 
            
        } catch (SQLException e) {
            System.out.println("Error al eliminar empleado: " + e.getMessage());
            return false;
        }
    }
}
