package lavador;

public final class Prato {
    private final int id;
    private final long tEntradaEscorredorMillis;

    public Prato(int id) {
        this.id = id;
        this.tEntradaEscorredorMillis = System.currentTimeMillis();
    }

    public int getId() { return id; }

    public long gettEntradaEscorredorMillis() {
        return tEntradaEscorredorMillis;
    }
}
