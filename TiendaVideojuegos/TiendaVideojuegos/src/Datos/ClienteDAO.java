/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

import Modelos.Cliente; // <-- Importa el "molde"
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
public class ClienteDAO {
  private Connection con;

    // Constructor que recibe la conexión
    public ClienteDAO(Connection con) {
        this.con = con;
    }
    
    // --- 1. REGISTRAR (Create) ---
    public boolean registrarCliente(Cliente cli) {
        String sql = "INSERT INTO Clientes (nombre, apellido, email, telefono) VALUES (?, ?, ?, ?)";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, cli.getNombre());
            ps.setString(2, cli.getApellido());
            ps.setString(3, cli.getEmail());
            ps.setString(4, cli.getTelefono());
            
            ps.executeUpdate();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error al registrar cliente: " + e.getMessage());
            return false;
        }
    }
    
    // --- 2. LISTAR (Read) ---
    public List<Cliente> listarClientes() {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM Clientes";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while(rs.next()) {
                Cliente cli = new Cliente();
                cli.setId_cliente(rs.getInt("id_cliente"));
                cli.setNombre(rs.getString("nombre"));
                cli.setApellido(rs.getString("apellido"));
                cli.setEmail(rs.getString("email"));
                cli.setTelefono(rs.getString("telefono"));
                
                lista.add(cli);
            }
            
        } catch (SQLException e) {
            System.out.println("Error al listar clientes: " + e.getMessage());
        }
        
        return lista;
    }
    
    // --- 3. ACTUALIZAR (Update) ---
    public boolean actualizarCliente(Cliente cli) {
        String sql = "UPDATE Clientes SET nombre = ?, apellido = ?, email = ?, telefono = ? WHERE id_cliente = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, cli.getNombre());
            ps.setString(2, cli.getApellido());
            ps.setString(3, cli.getEmail());
            ps.setString(4, cli.getTelefono());
            ps.setInt(5, cli.getId_cliente()); // ID para el WHERE
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al actualizar cliente: " + e.getMessage());
            return false;
        }
    }
    
    // --- 4. ELIMINAR (Delete) ---
    public boolean eliminarCliente(int idCliente) {
        String sql = "DELETE FROM Clientes WHERE id_cliente = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idCliente);
            
            int filasAfectadas = ps.executeUpdate();
            return filasAfectadas > 0; 
            
        } catch (SQLException e) {
            System.out.println("Error al eliminar cliente: " + e.getMessage());
            return false;
        }
    }  
}
