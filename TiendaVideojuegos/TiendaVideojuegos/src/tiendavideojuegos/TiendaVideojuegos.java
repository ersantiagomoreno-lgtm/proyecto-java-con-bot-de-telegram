/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package tiendavideojuegos;

import Datos.dbconnection;
import java.sql.Connection;
import Vista.LoginFrame;

/**
 *
 * @author Santiago
 */
public class TiendaVideojuegos {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
      
dbconnection conector = new dbconnection();
        Connection conexionPrincipal = conector.Conectar();

        // Si la conexión falla, no podemos continuar
        if (conexionPrincipal == null) {
            System.out.println("Error crítico: No se pudo conectar a la base de datos. Saliendo.");
            return; // Detiene la aplicación
        }
        
        // Mensaje útil para saber que la conexión (Paso 1) funcionó
        System.out.println("Conexión principal establecida."); 

        // --- PASO 2: Crear y mostrar la ventana de Login (LA GUI) ---
        // (Aquí ya no probamos el DAO en la consola)
        
        // Creamos la ventana y le pasamos la conexión
        LoginFrame ventanaLogin = new LoginFrame(conexionPrincipal);
        
        // Hacemos visible la ventana
        ventanaLogin.setVisible(true);
        
    }
    
}

