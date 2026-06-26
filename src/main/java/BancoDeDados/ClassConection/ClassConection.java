package BancoDeDados.ClassConection;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ClassConection {
    public static Connection getInstance () throws SQLException {
        try {
            String url = "jdbc:mysql://127.0.0.1:3306/sistema_delivery";
            String user = "root";
            String password = "";
            return DriverManager.getConnection(url,user,password);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
