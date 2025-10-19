import alg.*;
import modelo.Proceso;
import modelo.Resultado;
import java.util.ArrayList;
import java.util.List;

public class Main {
    private static List<Proceso> dataset() {
        List<Proceso> L = new ArrayList<>();
        L.add(new Proceso("P1", 0, 8, 2));
        L.add(new Proceso("P2", 1, 4, 1));
        L.add(new Proceso("P3", 2, 9, 3));
        L.add(new Proceso("P4", 3, 5, 4));
        return L;
    }
    public static void main(String[] args) {
        List<Proceso> procesos = dataset();
        Resultado r1 = FIFO.ejecutar(procesos);
        r1.imprimir("FCFS / FIFO");
        Resultado r2 = SJF.ejecutar(procesos);
        r2.imprimir("SJF (no expropiativo)");
        Resultado r3 = Prioridad.ejecutar(procesos);
        r3.imprimir("Prioridad (no expropiativo)");
        int quantum = 3;
        Resultado r4 = RoundRobin.ejecutar(procesos, quantum);
        r4.imprimir("Round Robin (q=" + quantum + ")");
    }
}
