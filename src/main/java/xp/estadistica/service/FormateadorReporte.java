package xp.estadistica.service;

import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import xp.estadistica.domain.ResumenEstadistico;

public class FormateadorReporte {

    private static final String SEPARADOR_PRINCIPAL = "==================================================";
    private static final String SEPARADOR_SECUNDARIO = "--------------------------------------------------";
    private static final int ANCHO_MAXIMO_BARRA = 25;

    public String formatearResumen(ResumenEstadistico resumen) {
        if (resumen == null) {
            throw new IllegalArgumentException("El resumen estadistico no puede ser nulo.");
        }
        StringBuilder sb = new StringBuilder();
        sb.append(SEPARADOR_PRINCIPAL).append(System.lineSeparator());
        sb.append("              RESUMEN ESTADISTICO").append(System.lineSeparator());
        sb.append(SEPARADOR_PRINCIPAL).append(System.lineSeparator());
        sb.append(lineaMetrica("Cantidad de datos (N)", String.valueOf(resumen.cantidad())));
        sb.append(lineaMetrica("Suma total", formatearNumero(resumen.suma())));
        sb.append(lineaMetrica("Minimo", formatearNumero(resumen.minimo())));
        sb.append(lineaMetrica("Maximo", formatearNumero(resumen.maximo())));
        sb.append(lineaMetrica("Rango", formatearNumero(resumen.rango())));
        sb.append(SEPARADOR_SECUNDARIO).append(System.lineSeparator());
        sb.append("MEDIDAS DE TENDENCIA CENTRAL").append(System.lineSeparator());
        sb.append(lineaMetrica("Media aritmetica", formatearNumero(resumen.media())));
        sb.append(lineaMetrica("Mediana", formatearNumero(resumen.mediana())));
        sb.append(lineaMetrica("Moda", formatearModas(resumen.modas())));
        sb.append(SEPARADOR_SECUNDARIO).append(System.lineSeparator());
        sb.append("MEDIDAS DE DISPERSION").append(System.lineSeparator());
        sb.append(lineaMetrica("Varianza poblacional", formatearNumero(resumen.varianzaPoblacional())));
        sb.append(lineaMetrica("Desviacion estandar poblacional", formatearNumero(resumen.desviacionPoblacional())));
        sb.append(lineaMetrica("Varianza muestral", formatearOpcional(resumen.varianzaMuestral())));
        sb.append(lineaMetrica("Desviacion estandar muestral", formatearOpcional(resumen.desviacionMuestral())));
        sb.append(SEPARADOR_SECUNDARIO).append(System.lineSeparator());
        sb.append("MEDIDAS DE POSICION").append(System.lineSeparator());
        sb.append(lineaMetrica("Cuartil 1 (Q1)", formatearNumero(resumen.q1())));
        sb.append(lineaMetrica("Cuartil 2 (Q2)", formatearNumero(resumen.q2())));
        sb.append(lineaMetrica("Cuartil 3 (Q3)", formatearNumero(resumen.q3())));
        sb.append(lineaMetrica("Rango intercuartilico (IQR)", formatearNumero(resumen.rangoIntercuartilico())));
        sb.append(SEPARADOR_SECUNDARIO).append(System.lineSeparator());
        sb.append("TABLA DE FRECUENCIAS").append(System.lineSeparator());
        agregarTablaFrecuencias(sb, resumen.tablaFrecuencias(), resumen.cantidad());
        sb.append(SEPARADOR_PRINCIPAL).append(System.lineSeparator());
        return sb.toString();
    }

    public String formatearNumero(double valor) {
        return String.format(Locale.US, "%.4f", valor);
    }

    public String formatearModas(List<Double> modas) {
        if (modas == null || modas.isEmpty()) {
            return "Sin moda (sin valores repetidos)";
        }
        return modas.stream()
                .map(this::formatearNumero)
                .collect(Collectors.joining(", "));
    }

    private String formatearOpcional(Double valor) {
        if (valor == null) {
            return "No aplica (requiere al menos 2 datos)";
        }
        return formatearNumero(valor);
    }

    private String lineaMetrica(String etiqueta, String valor) {
        return String.format(Locale.US, "%-34s: %s%n", etiqueta, valor);
    }

    private void agregarTablaFrecuencias(StringBuilder sb, Map<Double, Integer> frecuencias, int total) {
        int maxFrecuencia = frecuencias.values().stream().mapToInt(Integer::intValue).max().orElse(1);
        sb.append(String.format(Locale.US, "%-12s | %-6s | %-8s | %s%n", "Valor", "Frec.", "%", "Grafico"));
        for (Map.Entry<Double, Integer> entrada : frecuencias.entrySet()) {
            int freq = entrada.getValue();
            double porcentaje = (freq * 100.0) / total;
            int longitudBarra = Math.max(1, (int) Math.round((freq * (double) ANCHO_MAXIMO_BARRA) / maxFrecuencia));
            String barra = "*".repeat(longitudBarra);
            sb.append(String.format(
                    Locale.US,
                    "%-12s | %-6d | %6.2f%%  | %s%n",
                    formatearNumero(entrada.getKey()),
                    freq,
                    porcentaje,
                    barra
            ));
        }
    }
}
