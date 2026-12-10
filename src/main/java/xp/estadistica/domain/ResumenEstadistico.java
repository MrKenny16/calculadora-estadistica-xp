package xp.estadistica.domain;

import java.util.List;
import java.util.Map;

public record ResumenEstadistico(
        int cantidad,
        double suma,
        double minimo,
        double maximo,
        double rango,
        double media,
        double mediana,
        List<Double> modas,
        double varianzaPoblacional,
        double desviacionPoblacional,
        Double varianzaMuestral,
        Double desviacionMuestral,
        double q1,
        double q2,
        double q3,
        double rangoIntercuartilico,
        Map<Double, Integer> tablaFrecuencias
) {
}
