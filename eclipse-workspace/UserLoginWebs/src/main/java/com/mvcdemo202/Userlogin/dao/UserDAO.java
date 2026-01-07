package com.mvcdemo202.Userlogin.dao;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import com.mvcdemo202.Userlogin.db.DBConnect;

public class UserDAO {

    public boolean emailExists(String email) {
        boolean exists = false;
        try {
            DBConnect.connect();
            PreparedStatement ps = DBConnect.con.prepareStatement(
                "SELECT id FROM stu WHERE email=?"
            );
            ps.setString(1, email.trim());
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                exists = true;
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return exists;
    }

    public boolean registerUser(String name, String email, String password) {
        boolean success = false;

        if (!email.trim().toLowerCase().endsWith("@gmail.com")) {
            System.out.println("Invalid email: Only Gmail addresses allowed.");
            return false;
        }

        if (emailExists(email)) {
            System.out.println("Email already registered.");
            return false;
        }

        try {
            DBConnect.connect();
            PreparedStatement ps = DBConnect.con.prepareStatement(
                "INSERT INTO stu (name, email, password) VALUES (?, ?, ?)"
            );
            ps.setString(1, name.trim());
            ps.setString(2, email.trim());
            ps.setString(3, password.trim());

            int rows = ps.executeUpdate();
            success = rows > 0;

            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return success;
    }

    public boolean checkLogin(String email, String password) {
        boolean valid = false;
        try {
            DBConnect.connect();
            PreparedStatement ps = DBConnect.con.prepareStatement(
                "SELECT id FROM stu WHERE email=? AND password=?"
            );
            ps.setString(1, email.trim());
            ps.setString(2, password.trim());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                valid = true;
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return valid;
    }

    public String getNameByEmail(String email) {
        String name = null;
        try {
            DBConnect.connect();
            PreparedStatement ps = DBConnect.con.prepareStatement(
                "SELECT name FROM stu WHERE email=?"
            );
            ps.setString(1, email.trim());

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                name = rs.getString("name");
            }
            rs.close();
            ps.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return name;
    }
}





