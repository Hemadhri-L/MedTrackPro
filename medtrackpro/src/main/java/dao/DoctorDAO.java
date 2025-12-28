package dao;

import db.DBConnection;
import java.sql.*;

public class DoctorDAO {

    public static boolean register(String username, String password, String email) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO doctors(username, password, email) VALUES (?, ?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ps.setString(3, email);
            ps.executeUpdate();
            return true;
        } catch (SQLException e) {
            return false; // username duplicate etc.
        }
    }

    public static int login(String username, String password) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "SELECT id FROM doctors WHERE username=? AND password=?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, username);
            ps.setString(2, password);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return rs.getInt("id"); // doctor_id
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1;
    }
}
