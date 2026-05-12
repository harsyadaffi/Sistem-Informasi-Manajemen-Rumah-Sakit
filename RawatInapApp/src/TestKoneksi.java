import koneksi.koneksi;
import java.sql.Connection;

public class TestKoneksi {
    public static void main(String[] args) {
        Connection conn = koneksi.getConnection();
        
        if (conn != null) {
            System.out.println("Database terhubung!");
        } else {
            System.out.println("Database tidak terhubung!");
        }
    }
}