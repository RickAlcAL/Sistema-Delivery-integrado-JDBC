package BancoDeDados.Querys.Select;

import BancoDeDados.ClassConection.ClassConection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Select {

    public void selecionandoCardapio () throws SQLException {
        String select = "SELECT * FROM produtos";

        try (Connection conexao = ClassConection.getInstance()){
            PreparedStatement stmt = conexao.prepareStatement(select);
            java.sql.ResultSet rs = stmt.executeQuery();

            System.out.println(" ====== Cardapio ======");
            while (rs.next()){
                String nomeProduto = rs.getString(2);
                String precoProduto = rs.getString(3);
                System.out.println("Nome produto: " +nomeProduto + "|Preço do produto: " + precoProduto);
            }
            System.out.println(" ======================");
        }
    }
}
