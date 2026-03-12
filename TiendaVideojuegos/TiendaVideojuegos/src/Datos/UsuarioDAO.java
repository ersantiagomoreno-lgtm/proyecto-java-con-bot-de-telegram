/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

/**
 *
 * @author Santiago
 */

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsuarioDAO {

private Connection con;
    
    // Constructor que recibe la conexión
    public UsuarioDAO(Connection con) {
        this.con = con;
    }
    
    /**
     * Método para verificar el login de un usuario.
     * Recibe username y password (sin encriptar).
     * Devuelve el ROL (String) si el login es exitoso.
     * Devuelve NULL si el login falla.
     */
    public String login(String username, String password) { // <-- Llave del MÉTODO (abre)
        
        // Ahora seleccionamos el 'rol' en lugar de solo el 'id'
        String sql = "SELECT rol FROM Usuarios WHERE username = ? AND password_hash = SHA2(?, 256)";
        
        try { // <-- Llave del TRY (abre)
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            
            ResultSet rs = ps.executeQuery();
            
            // Verificamos si la consulta devolvió algún resultado
            if (rs.next()) {
                // Si encontró al usuario, devuelve el rol
                return rs.getString("rol"); 
            } else {
                // Si no encontró filas, el login es incorrecto
                return null; // Devuelve null si falla
            }
            
        } catch (SQLException e) { // <-- Llave del TRY (cierra) / Llave del CATCH (abre)
            System.out.println("Error al verificar login: " + e.getMessage());
            return null; // Devuelve null en caso de error
        }
    } 
    
} 