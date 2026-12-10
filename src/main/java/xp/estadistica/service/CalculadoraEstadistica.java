package xp.estadistica.service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import xp.estadistica.domain.ConjuntoDatos;
import xp.estadistica.domain.ResumenEstadistico;
import xp.estadistica.domain.TipoCalculo;
import xp.estadistica.exception.DatosInsuficientesException;

public class CalculadoraEstadistica {

    private static final int MINIMO_DATOS_BASICO = 1;
    private static final int MINIMO_DATOS_MUESTRAL = 2;

    public double calcularSuma(ConjuntoDatos datos) {
        validarMinimoDatos(datos, MINIMO_DATOS_BASICO);
        double suma = 0.0;
        for (double valor : datos.obtenerValores()) {
            suma += valor;
        }
        return suma;
    }

    public double calcularMinimo(ConjuntoDatos datos) {
        validarMinimoDatos(datos, MINIMO_DATOS_BASICO);
        return datos.obtenerOrdenados().get(0);
    }

    public double calcularMaximo(ConjuntoDatos datos) {
        validarMinimoDatos(datos, MINIMO_DATOS_BASICO);
        List<Double> ordenados = datos.obtenerOrdenados();
        return ordenados.get(ordenados.size() - 1);
    }

    public double calcularMedia(ConjuntoDatos datos) {
        validarMinimoDatos(datos, MINIMO_DATOS_BASICO);
        return calcularSuma(datos) / datos.cantidad();
    }

    public double calcularMediana(ConjuntoDatos datos) {
        validarMinimoDatos(datos, MINIMO_DATOS_BASICO);
        return calcularMedianaDeListaOrdenada(datos.obtenerOrdenados());
    }

    public List<Double> calcularModa(ConjuntoDatos datos) {
        validarMinimoDatos(datos, MINIMO_DATOS_BASICO);
        Map<Double, Integer> frecuencias = calcularTablaFrecuencias(datos);
        int frecuenciaMaxima = Collections.max(frecuencias.values());
        if (frecuenciaMaxima <= 1) {
            return Collections.emptyList();
        }
        List<Double> modas = new ArrayList<>();
        for (Map.Entry<Double, Integer> entrada : frecuencias.entrySet()) {
            if (entrada.getValue() == frecuenciaMaxima) {
                modas.add(entrada.getKey());
            }
        }
        return Collections.unmodifiableList(modas);
    }

    public Map<Double, Integer> calcularTablaFrecuencias(ConjuntoDatos datos) {
        validarMinimoDatos(datos, MINIMO_DATOS_BASICO);
        Map<Double, Integer> frecuencias = new TreeMap<>();
        for (double valor : datos.obtenerValores()) {
            frecuencias.merge(valor, 1, Integer::sum);
        }
        return Collections.unmodifiableMap(frecuencias);
    }

    public double calcularRango(ConjuntoDatos datos) {
        validarMinimoDatos(datos, MINIMO_DATOS_BASICO);
        return calcularMaximo(datos) - calcularMinimo(datos);
    }

    public double calcularVarianza(ConjuntoDatos datos, TipoCalculo tipo) {
        if (tipo == null) {
            throw new IllegalArgumentException("El tipo de calculo no puede ser nulo.");
        }
        int minimoRequerido = tipo == TipoCalculo.MUESTRAL ? MINIMO_DATOS_MUESTRAL : MINIMO_DATOS_BASICO;
        validarMinimoDatos(datos, minimoRequerido);
        double sumaCuadrados = calcularSumaCuadradosDesviaciones(datos);
        int divisor = tipo == TipoCalculo.MUESTRAL ? datos.cantidad() - 1 : datos.cantidad();
        return sumaCuadrados / divisor;
    }

    public double calcularDesviacionEstandar(ConjuntoDatos datos, TipoCalculo tipo) {
        return Math.sqrt(calcularVarianza(datos, tipo));
    }

    public double[] calcularCuartiles(ConjuntoDatos datos) {
        validarMinimoDatos(datos, MINIMO_DATOS_BASICO);
        List<Double> ordenados = datos.obtenerOrdenados();
        int n = ordenados.size();
        if (n == 1) {
            double unico = ordenados.get(0);
            return new double[] {unico, unico, unico};
        }
        double q2 = calcularMedianaDeListaOrdenada(ordenados);
        int mitad = n / 2;
        List<Double> mitadInferior = ordenados.subList(0, mitad);
        List<Double> mitadSuperior = n % 2 == 0
                ? ordenados.subList(mitad, n)
                : ordenados.subList(mitad + 1, n);
        double q1 = calcularMedianaDeListaOrdenada(mitadInferior);
        double q3 = calcularMedianaDeListaOrdenada(mitadSuperior);
        return new double[] {q1, q2, q3};
    }

    public double calcularRangoIntercuartilico(ConjuntoDatos datos) {
        double[] cuartiles = calcularCuartiles(datos);
        return cuartiles[2] - cuartiles[0];
    }

    public ResumenEstadistico generarResumen(ConjuntoDatos datos) {
        validarMinimoDatos(datos, MINIMO_DATOS_BASICO);
        double[] cuartiles = calcularCuartiles(datos);
        Double varianzaMuestral = datos.cantidad() >= MINIMO_DATOS_MUESTRAL
                ? calcularVarianza(datos, TipoCalculo.MUESTRAL)
                : null;
        Double desviacionMuestral = datos.cantidad() >= MINIMO_DATOS_MUESTRAL
                ? calcularDesviacionEstandar(datos, TipoCalculo.MUESTRAL)
                : null;
        return new ResumenEstadistico(
                datos.cantidad(),
                calcularSuma(datos),
                calcularMinimo(datos),
                calcularMaximo(datos),
                calcularRango(datos),
                calcularMedia(datos),
                calcularMediana(datos),
                calcularModa(datos),
                calcularVarianza(datos, TipoCalculo.POBLACIONAL),
                calcularDesviacionEstandar(datos, TipoCalculo.POBLACIONAL),
                varianzaMuestral,
                desviacionMuestral,
                cuartiles[0],
                cuartiles[1],
                cuartiles[2],
                cuartiles[2] - cuartiles[0],
                calcularTablaFrecuencias(datos)
        );
    }

    private double calcularSumaCuadradosDesviaciones(ConjuntoDatos datos) {
        double media = calcularMedia(datos);
        double sumaCuadrados = 0.0;
        for (double valor : datos.obtenerValores()) {
            double diferencia = valor - media;
            sumaCuadrados += diferencia * diferencia;
        }
        return sumaCuadrados;
    }

    protected double calcularMedianaDeListaOrdenada(List<Double> ordenados) {
        int n = ordenados.size();
        int mitad = n / 2;
        if (n % 2 == 1) {
            return ordenados.get(mitad);
        }
        return (ordenados.get(mitad - 1) + ordenados.get(mitad)) / 2.0;
    }

    protected void validarMinimoDatos(ConjuntoDatos datos, int minimoRequerido) {
        if (datos == null || datos.cantidad() < minimoRequerido) {
            throw new DatosInsuficientesException(
                    "Se requieren al menos " + minimoRequerido + " datos para este calculo."
            );
        }
    }
}
