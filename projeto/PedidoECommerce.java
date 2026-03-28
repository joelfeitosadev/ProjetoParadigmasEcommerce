package projeto;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Random;

class PedidoECommerce implements Runnable {
    private final String cliente;
    private final String produto;
    private final Random random = new Random();
    private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");

    private static final String CIANO = "\u001B[36m";
    private static final String AZUL = "\u001B[34m";
    private static final String VERMELHO = "\u001B[31m";
    private static final String AMARELO = "\u001B[33m";
    private static final String VERDE = "\u001B[32m";
    private static final String RESET = "\u001B[0m";

    public PedidoECommerce(String cliente, String produto) {
        this.cliente = cliente;
        this.produto = produto;
    }

    private void log(String mensagem, String cor) {
        System.out.println("[" + LocalTime.now().format(formatter) + "] [" + cliente + "] -> " + cor + mensagem + RESET);
    }

    @Override
    public void run() {
        try {
            log("Vitrine: Escolheu " + produto, CIANO);
            Thread.sleep(400 + random.nextInt(300));

            log("Realizando compra...", AZUL);
            Thread.sleep(800 + random.nextInt(500));

            log("Processando pagamento...", VERMELHO);
            Thread.sleep(800 + random.nextInt(500));

            log("Separando pedido...", AMARELO);
            Thread.sleep(800 + random.nextInt(500));

            log("Envio realizado!", VERDE);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}