package banking;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    public static Connection getConnection() {
        Connection con = null;

        try {
            con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/bank_management",
                "root",
                "Rudra@2026java"
            );

            System.out.println("Database Connected Successfully!");

        } catch (Exception e) {
            e.printStackTrace();
        }

        return con;
    }
    public static void main(String[] args) {

        Connection con = getConnection();

        if (con != null) {
            System.out.println("Connection Test Passed!");
        } else {
            System.out.println("Connection Failed!");
        }
    }
}
