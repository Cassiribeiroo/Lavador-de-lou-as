package lavador;

import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

// Escorredor (buffer FIFO limitado).

public class Escorredor {
	
	 private final BlockingQueue<Prato> fila;
	    private final AtomicInteger geradorId = new AtomicInteger(1);

	    public Escorredor(int capacidade) {
	        if (capacidade <= 0) throw new IllegalArgumentException("capacidade inválida");
	        this.fila = new ArrayBlockingQueue<>(capacidade);
	    }

	    // Cria um novo prato e o insere no escorredor (bloqueia se cheio). 
	    public void colocarPrato() throws InterruptedException {
	        Prato p = new Prato(geradorId.getAndIncrement());
	        fila.put(p);
	        System.out.printf("[Escorredor] Lavado -> prato %d (entrou no escorredor)%n", p.getId());
	    }

	    // Retira um prato do escorredor (bloqueia se vazio). 
	    public Prato retirarPrato() throws InterruptedException {
	        return fila.take();
	    }
}
