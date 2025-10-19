package modelo;

public class GanttEntry {
    public final String pid;
    public final int inicio;
    public final int fin;

    public GanttEntry(String pid, int inicio, int fin) {
        this.pid = pid;
        this.inicio = inicio;
        this.fin = fin;
    }

    @Override
    public String toString() {
        return String.format("| %s(%d-%d) ", pid, inicio, fin);
    }
}
