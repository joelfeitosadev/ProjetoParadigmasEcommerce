package projeto;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<PedidoECommerce> pedidos = new ArrayList<>();
        String[] produtosDisponiveis = {"Smartphone", "Notebook", "Smart TV", "Fone Bluetooth", "Monitor 144Hz"};
        String[] integrantesGrupo = {"Marcos Vinícios", "Kayky Gomes", "Marcos Gustavo", "Joel feitosa", "Alef William"};
        Random random = new Random();

        System.out.println("--- NOVO PEDIDO ---");
        System.out.print("Nome do cliente: ");
        String cliente = scanner.nextLine();

        System.out.println("Produtos disponíveis:");
        for (int i = 0; i < produtosDisponiveis.length; i++) {
            System.out.println((i + 1) + ". " + produtosDisponiveis[i]);
        }
        System.out.print("Escolha o número do produto: ");
        int escolhaProduto = scanner.nextInt();

        if (escolhaProduto >= 1 && escolhaProduto <= 5) {
            String produto = produtosDisponiveis[escolhaProduto - 1];
            pedidos.add(new PedidoECommerce(cliente, produto));

            for (int i = 0; i < 4; i++) {
                String produtoFantasma = produtosDisponiveis[random.nextInt(produtosDisponiveis.length)];
                pedidos.add(new PedidoECommerce(integrantesGrupo[i], produtoFantasma));
            }

            System.out.println("\nIniciando execução paralela...");
            ExecutorService executor = Executors.newFixedThreadPool(5);

            for (PedidoECommerce pedido : pedidos) {
                executor.submit(pedido);
            }

            executor.shutdown();
            try {
                executor.awaitTermination(1, TimeUnit.MINUTES);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }

            System.out.println("\nTodos os processos finalizados.");
        } else {
            System.out.println("Opção inválida. Execução cancelada.");
        }

        scanner.close();
    }
}
