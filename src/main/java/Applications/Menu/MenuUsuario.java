package Applications.Menu;

import BancoDeDados.Querys.Insert.Insert;
import BancoDeDados.Querys.Select.Select;
import Entities.InformacoesUsuario.InformacoesUsuario;
import Entities.Produtos.Produtos;
import Entities.Enums.Avisos;

import java.sql.SQLException;
import java.util.Scanner;
import java.util.InputMismatchException;

public class MenuUsuario {

    public void iniciarSistema() throws SQLException {
        Scanner scanner = new Scanner(System.in);
        InformacoesUsuario usuario = new InformacoesUsuario();
        System.out.println(Avisos.BEM_VINDO.getMensagem());

        System.out.print("Digite seu nome: ");
        String nome = scanner.nextLine();
        System.out.print("Digite seu endereço de entrega: ");
        String endereco = scanner.nextLine();
        usuario.setNomeCliente(nome);
        usuario.setEndereco(endereco);

        int opcao = 0;
        do {
            Select selecionando = new Select();
            System.out.println("\n========= MENU PRINCIPAL =========");
            selecionando.selecionandoCardapio();
            System.out.println("1 - Adicionar Hambúrguer ao Carrinho");
            System.out.println("2 - Adicionar Pizza ao Carrinho");
            System.out.println("3 - Adicionar Combo Sushi ao Carrinho");
            System.out.println("4 - Finalizar Pedido");
            System.out.println("5 - Sair");
            System.out.print("Escolha uma opção: ");

            try {
                opcao = scanner.nextInt();
                scanner.nextLine(); // Limpar o buffer

                switch (opcao) {
                    case 1:
                        usuario.adicionarAoCarrinho(new Produtos("Hambúrguer Artesanal Cheddar Bacon", 20.00));
                        break;

                    case 2:
                        usuario.adicionarAoCarrinho(new Produtos("Pizza Meio a Meio (Calabresa / Quatro Queijos)", 35.00));
                        break;

                    case 3:
                        usuario.adicionarAoCarrinho(new Produtos("Combo de Sushi Variado (20 peças)", 68.00));
                        break;

                    case 4:
                        if (usuario.getCarrinho().isEmpty()) {
                            System.out.println(Avisos.CARRINHO_VAZIO.getMensagem());
                        } else {
                            usuario.finalizarCarrinho();

                            System.out.println("\n==================================");
                            System.out.println("RESUMO DO PEDIDO");
                            System.out.println("Cliente: " + usuario.getNomeCliente());
                            System.out.println("Entrega em: " + usuario.getEndereco());
                            System.out.println("----------------------------------");
                            System.out.printf("Total a pagar: R$ %.2f\n", usuario.calcularTotal());
                            System.out.println(Avisos.PEDIDO_CONFIRMADO.getMensagem());
                            System.out.println("==================================");

                            Insert inserindo = new Insert();
                            inserindo.inserindoDadosTabela(nome, endereco, usuario.getCarrinho());

                            opcao = 6;
                        }
                        break;

                    case 5:
                        System.out.println(Avisos.SISTEMA_ENCERRADO.getMensagem());
                        opcao = 6;
                        break;
                    default:
                        System.out.println(Avisos.OPCAO_INVALIDA.getMensagem());
                        break;
                }

            } catch (InputMismatchException e) {
                System.out.println("\n[ERRO]: Entrada inválida! Por favor, digite apenas números inteiros.");
                scanner.nextLine();
                opcao = 0;
            }

        } while (opcao != 6);

        scanner.close();
    }
}