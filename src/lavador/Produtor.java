package lavador;

// Produtor: lava pratos e coloca no escorredor. 

public class Produtor implements Runnable{
	
	private final int idx;
    private final Escorredor escorredor;
    private final int tempoLavarMs;

    public Produtor(int idx, Escorredor escorredor, int tempoLavarMs) {
        this.idx = idx;
        this.escorredor = escorredor;
        this.tempoLavarMs = Math.max(0, tempoLavarMs);
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Thread.sleep(tempoLavarMs);
                escorredor.colocarPrato();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            System.out.printf("[Produtor-%d] Encerrando.%n", idx);
        }
    }
}
