package BancoDeDados.Querys.Delete;

import BancoDeDados.ClassConection.ClassConection;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class Delete {

    // Exclui um pedido específico pelo ID do pedido
    public void deletarPedido(int idPedido) {
        String deletePedido = "DELETE FROM pedidos WHERE id_pedido = " + idPedido;

        try (Connection conexao = ClassConection.getInstance();
             Statement stmt = conexao.createStatement()) {

            int lines = stmt.executeUpdate(deletePedido);
            if (lines > 0) {
                System.out.println("Pedido ID " + idPedido + " cancelado/deletado com sucesso!");
            }

        } catch (SQLException e) {
            throw new RuntimeException("Erro ao deletar pedido: " + e.getMessage(), e);
        }
    }
}