package alg;

import modelo.*;
import java.util.*;
import static util.Colecciones.clonar;

public class Prioridad {
    public static Resultado ejecutar(List<Proceso> entrada) {
        List<Proceso> procesos = clonar(entrada);
        procesos.sort(Comparator.comparingInt(p -> p.llegada));
        Resultado r = new Resultado();
        Map<String, Metrica> M = r.metricas;

        int tiempo = 0;
        int idx = 0;
        PriorityQueue<Proceso> listos = new PriorityQueue<>(Comparator
                .comparingInt((Proceso p) -> p.prioridad)
                .thenComparingInt(p -> p.llegada));

        while (idx < procesos.size() || !listos.isEmpty()) {
            while (idx < procesos.size() && procesos.get(idx).llegada <= tiempo) {
                Proceso p = procesos.get(idx++);
                listos.offer(p);
                M.putIfAbsent(p.id, new Metrica());
            }
            if (listos.isEmpty()) {
                tiempo = Math.max(tiempo, procesos.get(idx).llegada);
                continue;
            }
            Proceso actual = listos.poll();
            if (M.get(actual.id).tPrimeraRespuesta == -1) M.get(actual.id).tPrimeraRespuesta = tiempo;
            int inicio = tiempo;
            tiempo += actual.rafaga;
            int fin = tiempo;
            r.gantt.add(new GanttEntry(actual.id, inicio, fin));
            M.get(actual.id).tFinalizacion = fin;
            M.get(actual.id).retorno = fin - actual.llegada;
            M.get(actual.id).espera = M.get(actual.id).retorno - actual.rafaga;
            M.get(actual.id).respuesta = M.get(actual.id).tPrimeraRespuesta - actual.llegada;
        }
        return r;
    }
}
