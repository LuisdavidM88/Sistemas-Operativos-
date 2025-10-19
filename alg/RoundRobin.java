package alg;

import modelo.*;
import java.util.*;
import static util.Colecciones.clonar;

public class RoundRobin {
    public static Resultado ejecutar(List<Proceso> entrada, int quantum) {
        if (quantum <= 0) throw new IllegalArgumentException("Quantum debe ser positivo");
        List<Proceso> procesos = clonar(entrada);
        procesos.sort(Comparator.comparingInt(p -> p.llegada));
        Resultado r = new Resultado();
        Map<String, Metrica> M = r.metricas;

        Queue<Proceso> cola = new ArrayDeque<>();
        int tiempo = 0;
        int idx = 0;

        while (idx < procesos.size() || !cola.isEmpty()) {
            while (idx < procesos.size() && procesos.get(idx).llegada <= tiempo) {
                Proceso p = procesos.get(idx++);
                cola.offer(p);
                M.putIfAbsent(p.id, new Metrica());
            }
            if (cola.isEmpty()) {
                tiempo = Math.max(tiempo, procesos.get(idx).llegada);
                continue;
            }
            Proceso actual = cola.poll();
            Metrica met = M.get(actual.id);
            if (met.tPrimeraRespuesta == -1) met.tPrimeraRespuesta = tiempo;
            int inicio = tiempo;
            int ejecutar = Math.min(quantum, actual.restante);
            tiempo += ejecutar;
            actual.restante -= ejecutar;
            int fin = tiempo;
            r.gantt.add(new GanttEntry(actual.id, inicio, fin));
            while (idx < procesos.size() && procesos.get(idx).llegada <= tiempo) {
                Proceso p = procesos.get(idx++);
                cola.offer(p);
                M.putIfAbsent(p.id, new Metrica());
            }
            if (actual.restante > 0) {
                cola.offer(actual);
            } else {
                met.tFinalizacion = fin;
                met.retorno = fin - actual.llegada;
                met.espera = met.retorno - actual.rafaga;
                met.respuesta = met.tPrimeraRespuesta - actual.llegada;
            }
        }
        return r;
    }
}
