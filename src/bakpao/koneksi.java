package bakpao;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;
/**
 *
 * @author LENOVO THINKPAD A285
 */
class koneksi {
    private static Connection mysqlconfig;
    static Connection configDB()throws SQLException{
    try{
        String url = "jdbc:mysql://localhost:3306/pawshealthy";
        String user = "root";
        String pass = "";
        DriverManager.registerDriver(new com.mysql.jdbc.Driver());
        mysqlconfig = DriverManager.getConnection(url,user,pass);
    }
    catch (Exception e){
        System.err.println("koneksi gagal"+e.getMessage());
   
    }
    return mysqlconfig;
    }
}
