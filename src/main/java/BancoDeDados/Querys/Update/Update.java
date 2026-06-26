package BancoDeDados.Querys.Update;

import BancoDeDados.ClassConection.ClassConection;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Update {

    // Atualiza o endereço de um cliente específico pelo ID dele
    public void atualizarEnderecoCliente(int idCliente, String novoEndereco) {
        String updateEndereco = "UPDATE clientes SET endereco = '" + novoEndereco + "' " +
                "WHERE id_cliente = " + idCliente;

        try (Connection conexao = ClassConection.getInstance();
             Statement stmt = conexao.createStatement()) {

            int linhasAfetadas = stmt.executeUpdate(updateEndereco);
            if (linhasAfetadas > 0) {
                System.out.println("Endereço do cliente ID " + idCliente + " atualizado com sucesso!");
            } else {
                System.out.println("Cliente com ID " + idCliente + " não foi encontrado.");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar endereço: " + e.getMessage(), e);
        }
    }

    // Atualiza o preço de um produto baseado no ID dele
    public void atualizarPrecoProduto(int idProduto, double novoPreco) {
        String updatePreco = "UPDATE produtos SET preco_produto = " + novoPreco + " " +
                "WHERE id_produto = " + idProduto;

        try (Connection conexao = ClassConection.getInstance();
             Statement stmt = conexao.createStatement()) {

            int lines = stmt.executeUpdate(updatePreco);
            if (lines > 0) {
                System.out.println("Preço do produto ID " + idProduto + " atualizado!");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao atualizar preço do produto: " + e.getMessage(), e);
        }
    }
}