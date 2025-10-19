package modelo;

import java.util.*;

public class Resultado {
    public final List<GanttEntry> gantt = new ArrayList<>();
    public final Map<String, Metrica> metricas = new LinkedHashMap<>();

    public double promedioEspera() {
        return metricas.values().stream().mapToInt(m -> m.espera).average().orElse(0.0);
    }
    public double promedioRetorno() {
        return metricas.values().stream().mapToInt(m -> m.retorno).average().orElse(0.0);
    }
    public double promedioRespuesta() {
        return metricas.values().stream().mapToInt(m -> m.respuesta).average().orElse(0.0);
    }

    public String formatoGantt() {
        StringBuilder sb = new StringBuilder();
        for (GanttEntry g : gantt) sb.append(g.toString());
        sb.append("|");
        return sb.toString();
    }

    public void imprimir(String titulo) {
        System.out.println("==== " + titulo + " ====");
        System.out.println("Gantt: " + formatoGantt());
        System.out.println("Proceso | Espera | Retorno | Respuesta");
        for (var e : metricas.entrySet()) {
            var m = e.getValue();
            System.out.printf("%7s | %6d | %7d | %8d%n", e.getKey(), m.espera, m.retorno, m.respuesta);
        }
        System.out.printf("Promedios -> Espera: %.2f  Retorno: %.2f  Respuesta: %.2f%n%n",
                promedioEspera(), promedioRetorno(), promedioRespuesta());
    }
}
