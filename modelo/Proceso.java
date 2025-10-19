package modelo;

public class Proceso implements Cloneable {
    public final String id;
    public final int llegada;
    public final int rafaga;
    public final int prioridad;
    public int restante;

    public Proceso(String id, int llegada, int rafaga, int prioridad) {
        this.id = id;
        this.llegada = llegada;
        this.rafaga = rafaga;
        this.prioridad = prioridad;
        this.restante = rafaga;
    }

    @Override
    public Proceso clone() {
        Proceso p = new Proceso(this.id, this.llegada, this.rafaga, this.prioridad);
        p.restante = this.restante;
        return p;
    }

    @Override
    public String toString() {
        return String.format("%s(llegada=%d, rafaga=%d, prio=%d)", id, llegada, rafaga, prioridad);
    }
}
