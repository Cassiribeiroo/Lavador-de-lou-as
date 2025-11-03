package lavador;

/*
 * Main - Simulação do problema Produtor-Consumidor no cenário de "pratos".
 * Produtor(es): lavam pratos e colocam no escorredor (capacidade limitada).
 * Consumidor(es): retiram do escorredor, secam e guardam.
 */

public class Main {
	
	private static final int CAP_ESCORREDOR = 10;
    private static final int N_PRODUTORES = 2;
    private static final int N_CONSUMIDORES = 2;
    private static final int TEMPO_LAVAR_MS = 90;
    private static final int TEMPO_SECAR_GUARDAR_MS = 100;
    private static final int EXECUTAR_POR_SEGUNDOS = 8;

    public static void main(String[] args) throws InterruptedException {
        final Escorredor escorredor = new Escorredor(CAP_ESCORREDOR);

        // Threads de produtores
        Thread[] produtores = new Thread[N_PRODUTORES];
        for (int i = 0; i < N_PRODUTORES; i++) {
            Produtor prod = new Produtor(i + 1, escorredor, TEMPO_LAVAR_MS);
            produtores[i] = new Thread(prod, "Produtor-" + (i + 1));
            produtores[i].start();
        }

        // Threads de consumidores
        Thread[] consumidores = new Thread[N_CONSUMIDORES];
        for (int i = 0; i < N_CONSUMIDORES; i++) {
            Consumidor cons = new Consumidor(i + 1, escorredor, TEMPO_SECAR_GUARDAR_MS);
            consumidores[i] = new Thread(cons, "Consumidor-" + (i + 1));
            consumidores[i].start();
        }

        // Execução controlada
        if (EXECUTAR_POR_SEGUNDOS > 0) {
            Thread.sleep(EXECUTAR_POR_SEGUNDOS * 1000L);

            for (Thread t : produtores) t.interrupt();
            for (Thread t : consumidores) t.interrupt();
            for (Thread t : produtores) t.join();
            for (Thread t : consumidores) t.join();

            System.out.println("[Main] Simulação encerrada.");
        }
    }

}
