package db;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnection {

    private static final String URL =
        "jdbc:mysql://mainline.proxy.rlwy.net:40617/railway?useSSL=false&serverTimezone=UTC";
    private static final String USER = "root";
    private static final String PASS = "NippakCfMshnYYoJpMKoGxWNZFuaSoVQ";

    static {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static Connection getConnection() throws Exception {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
