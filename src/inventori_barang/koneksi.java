package inventori_barang;
/**
*
* @Author Kelompok 2
    Hiyatul Wizdan - 202143500107
    Indah Rizki Amelia - 202143500179
    Ferryansyah Putra - 202243570059
    Ade Kurniawan - 202443579020
    Arief Rahman Hakim - 202443570048
*/

import java.sql.*;
import javax.swing.JOptionPane;

public class koneksi {
    public Connection conn;
    public koneksi(){}

    public Connection openkoneksi() throws ClassNotFoundException{
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            String connURL = "jdbc:mysql://localhost:3307/inventori_gudang?autoReconnect=true&useSSL=false"
                    + "&useUnicode=true&useJDBCCompliantTimezoneShift=true&useLegacyDatetimeCode=false&serverTimezone=UTC";
            String user = "root";
            String password = "";
            conn = DriverManager.getConnection(connURL, user, password);
            return conn;
        }catch(SQLException e){
            JOptionPane.showMessageDialog(null, "Tidak ada koneksi yang terbuka atau salah konfigurasi database.");
            return null;
        }
    }
    
    public void closekoneksi() throws SQLException{
        try{
            if(conn != null){
                System.out.print("Tutup Koneksi\n");
            }
        }catch(Exception ex){
        }
    } 
}
