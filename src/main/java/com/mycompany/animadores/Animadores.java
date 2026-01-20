/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.animadores;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 *
 * @author Igor
 */
public class Animadores {

    public static void main(String[] args) {
        try {
            String url = "jdbc:mysql://localhost:3306/animadores?serverTimezone=UTC";
            String user = "root";
            String pass = "";
            
            Connection conn = DriverManager.getConnection(url, user, pass);
            Statement stmt = conn.createStatement();
            
            ResultSet rs = stmt.executeQuery("SELECT * FROM animadores");
            
            while (rs.next()) {
                System.out.println(rs.getInt("id") + " - " + rs.getString("nombre"));
            }
            
            rs.close();
            stmt.close();
            conn.close();
        } catch (SQLException ex) {
            System.getLogger(Animadores.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
    }
}
