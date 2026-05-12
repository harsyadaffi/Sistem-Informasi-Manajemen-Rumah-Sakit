package koneksi;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class koneksi {
    
    // Method untuk koneksi ke database
    public static Connection getConnection() {
        Connection conn = null;
        
        try {
            // URL database (sesuaikan dengan XAMPP)
            String url = "jdbc:mysql://localhost:3306/rawat_inap";
            String user = "root";
            String password = "";
            
            // Driver MySQL
            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
            
            // Membuat koneksi
            conn = DriverManager.getConnection(url, user, password);
            
            System.out.println("Koneksi Berhasil!");
            
        } catch (SQLException e) {
            System.out.println("Koneksi Gagal: " + e.getMessage());
        }
        
        return conn;
    }
}