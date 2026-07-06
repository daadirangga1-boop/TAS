
package koneksi;
import java.sql.*;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
public class koneksi {
    public static Connection getConnection(){
        Connection conn = null;
        try{
            String url = "jdbc:mysql://localhost:3306/db_penyewaan_lapangan";
            String username = "root";
            String password = "";
            conn = DriverManager.getConnection(url, username, password);
            System.out.println("Koneksi Berhasil!");
        }catch (SQLException e) {
            System.out.println("Koneksi Gagal!" + e);
    }
        return conn;
}
    public static void main(String[] args) {
        getConnection();
        System.out.println("berhasil");
   }
}
