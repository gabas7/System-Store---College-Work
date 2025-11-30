 package system_main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import system_DAO.Item_DAO;
import system_model.Item;
import system_model.Produto;
import system_model.Servico;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Item_DAO dao = new Item_DAO();
        List<Item> carrinhoDeCompras = new ArrayList<>(); 

        int opcao = 0;

        while (opcao != 6) {
            System.out.println("\n| SYSTEM STORE |");
            System.out.println("1. Cadastrar NOVO Item");
            System.out.println("2. Listar Itens Disponíveis");
            System.out.println("3. Adicionar Item ao Carrinho");
            System.out.println("4. Ver Meu Carrinho");
            System.out.println("5. DELETAR Item");
            System.out.println("6. Sair");
            System.out.print("Digite apenas o número ");
            opcao = scanner.nextInt();
            scanner.nextLine(); 

            switch (opcao) {
                case 1:
                    // CADASTRAR
                    System.out.println("\n   |CADASTRO|   ");
                    System.out.print("Digite (1) para Produtos "
                    		+ "Digite (2) para Serviços ");
                    int tipo = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Nome: ");
                    String nome = scanner.nextLine();
                    System.out.print("Preço: ");
                    double preco = scanner.nextDouble();
                    scanner.nextLine();
                    
                    Item novoItem = null;

                    if (tipo == 1) {
                        System.out.print("Marca do Produto: ");
                        String marca = scanner.nextLine();
                        novoItem = new Produto(nome, preco, marca);
                    } else {
                        System.out.print("Tipo do Serviço (ex: Manutenção): ");
                        String tipoServico = scanner.nextLine();
                        novoItem = new Servico(nome, preco, tipoServico);
                    }

                    dao.cadastrar(novoItem); 
                    break;

                case 2:
                    // LISTAR
                    System.out.println("\n | Itens na Loja | ");
        
                    for (Item item : dao.listarTodos()) {
                        System.out.println(item.toString());
                    }
                    break;

                case 3:
                    System.out.print("\nDigite o ID do item para adicionar ao carrinho: ");
                    int idParaComprar = scanner.nextInt();
                    
                    // Verifica se existe no banco
                    List<Item> todosItens = dao.listarTodos();
                    boolean achou = false;
                    
                    for (Item item : todosItens) {
                        if (item.getId() == idParaComprar) {
                            carrinhoDeCompras.add(item); // Adiciona na lista temporária
                            System.out.println("Item adicionado ao carrinho: " + item.getNome());
                            achou = true;
                            break;
                        }
                    }
                    if (!achou) System.out.println("Item não encontrado!");
                    break;

                case 4:
                    // VER CARRINHO
                    System.out.println("\n| Seu Carrinho de Compras |");
                    double total = 0;
                    if (carrinhoDeCompras.isEmpty()) {
                        System.out.println("O carrinho está vazio.");
                    } else {
                        for (Item item : carrinhoDeCompras) {
                            System.out.println(item.toString());
                            total += item.getPreco();
                        }
                        System.out.printf("Valor Total: R$ %.2f\n", total);
                    }
                    break;

                case 5:
                    // DELETAR
                    System.out.print("\nDigite o ID do item para deletar do banco: ");
                    int idDeletar = scanner.nextInt();
                    dao.deletar(idDeletar);
                    break;

                case 6:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }
        scanner.close();
    }
}