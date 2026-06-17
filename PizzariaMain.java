import java.util.ArrayList;
import java.util.Scanner;

public class PizzariaMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Pizza> cardapio = new ArrayList<>();
        int opcao;

        do {
            System.out.println("\n SISTEMA - PIZZARIA ");
            System.out.println("1. Adicionar pizza (Salgada ou Doce)");
            System.out.println("2. Ver cardápio completo");
            System.out.println("3. Buscar por nome");
            System.out.println("4. Remover pizza");
            System.out.println("5. Sair");
            System.out.print("Escolha: ");
            opcao = Integer.parseInt(sc.nextLine());

            switch (opcao) {
                case 1:
                    System.out.println("Tipo: (1) Pizza Salgada  (2) Pizza Doce");
                    System.out.print("Escolha o tipo: ");
                    int tipo = Integer.parseInt(sc.nextLine());

                    System.out.print("Nome da pizza: ");
                    String nome = sc.nextLine();
                    System.out.print("Preço: ");
                    double preco = Double.parseDouble(sc.nextLine());

                    if (tipo == 1) {
                        System.out.print("Ingrediente especial: ");
                        String ingrediente = sc.nextLine();
                        PizzaSalgada ps = new PizzaSalgada(nome, preco, ingrediente);
                        cardapio.add(ps);
                    } else if (tipo == 2) {
                        System.out.print("Cobertura extra: ");
                        String cobertura = sc.nextLine();
                        System.out.print("Recheio doce: ");
                        String recheio = sc.nextLine();
                        PizzaDoce pd = new PizzaDoce(nome, preco, cobertura, recheio);
                        cardapio.add(pd);
                    } else {
                        System.out.println("Tipo inválido!");
                    }
                    break;

                case 2:
                    if (cardapio.isEmpty()) {
                        System.out.println("O cardápio está vazio!");
                    } else {
                        System.out.println("\n--- Cardápio ---");
                        for (Pizza p : cardapio) {
                            p.exibirDados();
                        }
                        System.out.println("Total de itens: " + cardapio.size());
                    }
                    break;

                case 3:
                    System.out.print("Digite o nome a buscar: ");
                    String busca = sc.nextLine();
                    boolean encontrou = false;
                    for (Pizza p : cardapio) {
                        if (p.getNome().toLowerCase().contains(busca.toLowerCase())) {
                            p.exibirDados();
                            encontrou = true;
                        }
                    }
                    if (!encontrou) {
                        System.out.println("Nenhuma pizza encontrada com esse nome.");
                    }
                    break;

                case 4:
                    if (cardapio.isEmpty()) {
                        System.out.println("O cardápio está vazio!");
                    } else {
                        System.out.println("\n--- Itens do cardápio ---");
                        for (int i = 0; i < cardapio.size(); i++) {
                            System.out.print((i + 1) + ". ");
                            cardapio.get(i).exibirDados();
                        }
                        System.out.print("Digite o número do item a remover: ");
                        int numero = Integer.parseInt(sc.nextLine());
                        if (numero >= 1 && numero <= cardapio.size()) {
                            cardapio.remove(numero - 1);
                            System.out.println("Pizza removida com sucesso!");
                        } else {
                            System.out.println("Número inválido!");
                        }
                    }
                    break;

                case 5:
                    System.out.println("Saindo...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 5);

        sc.close();
    }
}
