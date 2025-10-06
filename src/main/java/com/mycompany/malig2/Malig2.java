/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.malig2;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.swing.JOptionPane;

/**
 *
 * @author CL3-PC08
 */
public class Malig2 {
    public static Connection conn() {
try {
            String url = "jdbc:ucanaccess://C:\\Users\\CL3-PC08\\Documents\\Malig.accdb";
            Connection conn = DriverManager.getConnection(url);
            return conn;
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);
        }
        return null;
    }
    
public static void main(String[] args){
}

}
