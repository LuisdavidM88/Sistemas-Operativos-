package util;

import modelo.Proceso;
import java.util.ArrayList;
import java.util.List;

public class Colecciones {
    public static List<Proceso> clonar(List<Proceso> base) {
        List<Proceso> copia = new ArrayList<>();
        for (Proceso p : base) copia.add(p.clone());
        return copia;
    }
}
