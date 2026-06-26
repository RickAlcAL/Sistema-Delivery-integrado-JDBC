package Entities.Cardapio;

import BancoDeDados.Querys.Insert.Insert;
import Entities.Produtos.Produtos;

public class Cardapio {
    private Produtos [] cardapioProdutos = {
            new Produtos("Hambúrguer Artesanal Cheddar Bacon", 20.00),
            new Produtos("Pizza Meio a Meio (Calabresa / Quatro Queijos)", 35.00),
            new Produtos("Combo de Sushi Variado (20 peças)",68.00)
            
    };
    Insert insert = new Insert();
    public Produtos[] getCardapioProdutos() {
        return cardapioProdutos;
    }
}
