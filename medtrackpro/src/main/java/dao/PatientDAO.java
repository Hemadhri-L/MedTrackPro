package db;

import java.sql.*;
import java.util.*;

public class PatientDAO {

    public static void addPatient(String name, int age, String gender) throws Exception {
        String sql = """
            INSERT INTO patients
            (doctor_id, name, heart_rate, temperature, spo2, status)
            VALUES (1, ?, 80, 37.0, 98, 'NORMAL')
        """;

        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setString(1, name);
            ps.executeUpdate();
        }
    }

    public static List<Object[]> fetchPatients() throws Exception {
        List<Object[]> list = new ArrayList<>();

        String sql = "SELECT * FROM patients";

        try (Connection c = DBConnection.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                list.add(new Object[]{
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getInt("heart_rate"),
                    rs.getDouble("temperature"),
                    rs.getInt("spo2"),
                    rs.getString("status")
                });
            }
        }
        return list;
    }

    public static void deletePatient(int id) throws Exception {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps =
                     c.prepareStatement("DELETE FROM patients WHERE id=?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
