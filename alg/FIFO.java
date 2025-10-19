package alg;

import modelo.*;
import java.util.*;
import static util.Colecciones.clonar;

public class FIFO {
    public static Resultado ejecutar(List<Proceso> entrada) {
        List<Proceso> procesos = clonar(entrada);
        procesos.sort(Comparator.comparingInt(p -> p.llegada));

        Resultado r = new Resultado();
        Map<String, Metrica> M = r.metricas;

        int tiempo = 0;
        for (Proceso p : procesos) {
            M.putIfAbsent(p.id, new Metrica());
            if (tiempo < p.llegada) tiempo = p.llegada;
            if (M.get(p.id).tPrimeraRespuesta == -1) M.get(p.id).tPrimeraRespuesta = tiempo;
            int inicio = tiempo;
            tiempo += p.rafaga;
            int fin = tiempo;
            r.gantt.add(new GanttEntry(p.id, inicio, fin));
            M.get(p.id).tFinalizacion = fin;
            M.get(p.id).retorno = fin - p.llegada;
            M.get(p.id).espera = M.get(p.id).retorno - p.rafaga;
            M.get(p.id).respuesta = M.get(p.id).tPrimeraRespuesta - p.llegada;
        }
        return r;
    }
}
