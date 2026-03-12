/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Datos;

import Modelos.Producto;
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
public class ProductoDAO {
    
private Connection con;
private ProductoDAO productoDAO;

    // Constructor que recibe la conexión
    public ProductoDAO(Connection con) {
        this.con = con;
    }   
    public boolean registrarProducto(Producto prod) {
        String sql = "INSERT INTO Productos (titulo, plataforma, genero, precio_venta, stock) VALUES (?, ?, ?, ?, ?)";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, prod.getTitulo());
            ps.setString(2, prod.getPlataforma());
            ps.setString(3, prod.getGenero());
            ps.setDouble(4, prod.getPrecio_venta());
            ps.setInt(5, prod.getStock());
            
            ps.executeUpdate();
            return true;
            
        } catch (SQLException e) {
            System.out.println("Error al registrar producto: " + e.getMessage());
            return false;
        }
    }
    
    public List<Producto> listarProductos() {
        List<Producto> lista = new ArrayList<>();
        String sql = "SELECT * FROM Productos";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            // Iteramos sobre todos los resultados
            while(rs.next()) {
                // Creamos un objeto Producto por cada fila
                Producto prod = new Producto();
                prod.setId_producto(rs.getInt("id_producto"));
                prod.setTitulo(rs.getString("titulo"));
                prod.setPlataforma(rs.getString("plataforma"));
                prod.setGenero(rs.getString("genero"));
                prod.setPrecio_venta(rs.getDouble("precio_venta"));
                prod.setStock(rs.getInt("stock"));
                
                // Añadimos el producto a la lista
                lista.add(prod);
            }
            
        } catch (SQLException e) {
            System.out.println("Error al listar productos: " + e.getMessage());
        }
        
        return lista;
    }
    
    public boolean eliminarProducto(int idProducto) {
        String sql = "DELETE FROM Productos WHERE id_producto = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, idProducto);
            
            int filasAfectadas = ps.executeUpdate();
            
            // Si filasAfectadas > 0, significa que sí se borró
            return filasAfectadas > 0; 
            
        } catch (SQLException e) {
            System.out.println("Error al eliminar producto: " + e.getMessage());
            return false;
        }
    }
    
    public boolean actualizarProducto(Producto prod) {
        String sql = "UPDATE Productos SET titulo = ?, plataforma = ?, genero = ?, precio_venta = ?, stock = ? WHERE id_producto = ?";
        
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, prod.getTitulo());
            ps.setString(2, prod.getPlataforma());
            ps.setString(3, prod.getGenero());
            ps.setDouble(4, prod.getPrecio_venta());
            ps.setInt(5, prod.getStock());
            ps.setInt(6, prod.getId_producto()); 
            
            int filasAfectadas = ps.executeUpdate();
            
            // Si filasAfectadas > 0, significa que sí se actualizó
            return filasAfectadas > 0;
            
        } catch (SQLException e) {
            System.out.println("Error al actualizar producto: " + e.getMessage());
            return false;
        }
    }
}
