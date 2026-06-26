package Entities.InformacoesUsuario;

import Entities.Produtos.Produtos;
import java.util.ArrayList;
import java.util.List;

public class InformacoesUsuario {
    private int idCliente; // NOVO: Guarda o ID gerado pelo banco para este cliente
    private String nomeCliente;
    private String endereco;
    private List<Produtos> carrinho;
    private boolean pedidoFinalizado = false;

    public InformacoesUsuario(String nomeCliente, String endereco) {
        this.nomeCliente = nomeCliente;
        this.endereco = endereco;
        this.carrinho = new ArrayList<>();
    }

    public InformacoesUsuario() {
        this.carrinho = new ArrayList<>();
    }

    public void adicionarAoCarrinho(Produtos produto) {
        if (pedidoFinalizado) {
            System.out.println("\n[AVISO]: Não é possível adicionar itens. Seu pedido já foi enviado para a cozinha!");
            return;
        }
        if (produto != null) {
            this.carrinho.add(produto);
            System.out.println(produto.getNomeProduto() + " adicionado ao carrinho!");
        }
    }

    public void finalizarCarrinho() {
        this.pedidoFinalizado = true;
    }

    public double calcularTotal() {
        double total = 0.0;
        for (Produtos p : carrinho) {
            total += p.getPrecoProduto();
        }
        return total;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public List<Produtos> getCarrinho() {
        return carrinho;
    }
}