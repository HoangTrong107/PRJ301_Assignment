/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

/**
 *
 * @author Nhat ANh
 */
import java.sql.Connection;
import java.sql.DriverManager;

public class DBContext {

    private static final String URL
            = "jdbc:sqlserver://DESKTOP-4I43H9G:1433;databaseName=P42_FALL2025;encrypt=false";
    private static final String USER = "sa";
    private static final String PASS = "sa";

    public static Connection getConnection() throws Exception {
        Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
