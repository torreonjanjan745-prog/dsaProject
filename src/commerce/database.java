/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Samsung
 */
package commerce;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class database {

    private static final String URL =
        "jdbc:mysql://localhost:3306/commerce_db";

    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection connect() {

        try {
            Connection con = DriverManager.getConnection(
                URL, USER, PASSWORD
            );

            System.out.println("DATABASE CONNECTED!");

            return con;

        } catch (SQLException e) {

            System.out.println("DATABASE CONNECTION FAILED!");
            e.printStackTrace();

            return null;
        }
    }
}

