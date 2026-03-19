package proyectousuarios;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class ProyectoCrediCampo {

    // Configuración de la conexión (XAMPP)
    static String url = "jdbc:mysql://localhost:3306/credicampo_db";
    static String user = "root";
    static String pass = ""; 
    static Connection con;

    public static void main(String[] args) {
        try {
            // 1. Intentar la conexión
            con = DriverManager.getConnection(url, user, pass);
            System.out.println("✅ Conexion establecida con exito.");

            // 2. INSERTAR (C de CRUD - Create)
            // Usamos un ID fijo (1) para la prueba
            insertarCliente(1, "Brayan Enriquez", "3001234567");

            // 3. CONSULTAR (R de CRUD - Read)
            consultarClientes();

        } catch (Exception e) {
            System.out.println("❌ Error detectado: " + e.getMessage());
        }
    }

    // Método para INSERTAR datos
    public static void insertarCliente(int id, String nombre, String tel) throws SQLException {
        // Esta instrucción inserta o actualiza si el ID ya existe para evitar errores de duplicado
        String sql = "INSERT INTO clientes (id, nombre, telefono) VALUES (?, ?, ?) "
                   + "ON DUPLICATE KEY UPDATE nombre=nombre";
        
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, id);
        ps.setString(2, nombre);
        ps.setString(3, tel);
        ps.executeUpdate();
        System.out.println("➕ Registro procesado correctamente en la tabla 'clientes'.");
    }

    // Método para CONSULTAR datos
    public static void consultarClientes() throws SQLException {
        Statement st = con.createStatement();
        ResultSet rs = st.executeQuery("SELECT * FROM clientes");
        
        System.out.println("\n--- LISTA DE CLIENTES EN CREDICAMPO ---");
        while (rs.next()) {
            System.out.println("ID: " + rs.getInt("id") + 
                               " | Nombre: " + rs.getString("nombre") + 
                               " | Tel: " + rs.getString("telefono"));
        }
        System.out.println("---------------------------------------");
    }
}