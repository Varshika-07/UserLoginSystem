package com.mvcdemo202.Userlogin.db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {

    public static Connection con;

    public static Connection connect() {
        try {
            if (con == null || con.isClosed()) {
                Class.forName("com.mysql.cj.jdbc.Driver");
                con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/student",
                    "root",
                    "tiger"
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return con;
    }
}



