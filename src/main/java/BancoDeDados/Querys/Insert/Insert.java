package BancoDeDados.Querys.Insert;

import BancoDeDados.ClassConection.ClassConection;
import Entities.Produtos.Produtos;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.List;

public class Insert {

    public void inserindoDadosTabela(String nomeCliente, String endereco, List<Produtos> carrinho) throws SQLException {

        String insertCliente = "INSERT INTO clientes (nome_cliente, endereco) " +
                "VALUES ('" + nomeCliente + "', '" + endereco + "')";

        try (Connection conexao = ClassConection.getInstance();
             Statement stmt = conexao.createStatement()) {
            stmt.executeUpdate(insertCliente);
            for (Produtos produto : carrinho) {
                if (produto != null) {
                    // Mapeia qual é o ID correto do produto no seu banco
                    int idProdutoBanco = descobrirIdProduto(produto.getNomeProduto());

                    String insertPedidos = "INSERT INTO pedidos (id_cliente, id_produto) VALUES " +
                            "(LAST_INSERT_ID(), " + idProdutoBanco + ")";

                    stmt.executeUpdate(insertPedidos);
                }
            }

            System.out.println("Pedido completo registrado no MySQL com sucesso!");

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao salvar pedido: " + e.getMessage(), e);
        }
    }

    //metodo feito pela i.a
    private int descobrirIdProduto(String nomeProduto) {
        switch (nomeProduto) {
            case "Hambúrguer Artesanal Cheddar Bacon": return 1;
            case "Pizza Meio a Meio (Calabresa / Quatro Queijos)": return 2;
            case "Combo de Sushi Variado (20 peças)": return 3;
            default: return 1; // Fallback de segurança
        }
    }
}