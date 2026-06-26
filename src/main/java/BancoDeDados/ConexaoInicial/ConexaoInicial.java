package BancoDeDados.ConexaoInicial;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoInicial {
    static void main(String[] args) throws SQLException {
        String url = "jdbc:mysql://127.0.0.1:3306";
        String user = "root";
        String password = "";

        try (Connection conexao = DriverManager.getConnection(url,user,password)){
            System.out.println("Conexão Feita");
        }catch (SQLException e){
            throw new RuntimeException(e);
        }
    }
}
