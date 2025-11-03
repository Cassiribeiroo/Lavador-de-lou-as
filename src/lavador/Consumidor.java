package lavador;

// Consumidor: retira do escorredor, seca e guarda. 

public class Consumidor implements Runnable{
	
	private final int idx;
    private final Escorredor escorredor;
    private final int tempoSecarGuardarMs;

    private long totalPermanencia = 0;
    private long totalConsumidos  = 0;

    public Consumidor(int idx, Escorredor escorredor, int tempoSecarGuardarMs) {
        this.idx = idx;
        this.escorredor = escorredor;
        this.tempoSecarGuardarMs = Math.max(0, tempoSecarGuardarMs);
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Prato p = escorredor.retirarPrato();
                long permanencia = System.currentTimeMillis() - p.gettEntradaEscorredorMillis();

                Thread.sleep(tempoSecarGuardarMs);

                totalPermanencia += permanencia;
                totalConsumidos++;

                System.out.printf("[Consumidor-%d] Seco/guardado -> prato %d | permaneceu %d ms%n",
                        idx, p.getId(), permanencia);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            if (totalConsumidos > 0) {
                long media = totalPermanencia / totalConsumidos;
                System.out.printf("[Consumidor-%d] Média de permanência: %d ms (%d pratos)%n",
                        idx, media, totalConsumidos);
            }
            System.out.printf("[Consumidor-%d] Encerrando.%n", idx);
        }
    }
}
