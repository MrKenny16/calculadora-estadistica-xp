package xp.estadistica;

import java.util.List;
import java.util.Objects;

public final class Aserciones {

    private Aserciones() {
    }

    public static void afirmarIgual(Object esperado, Object actual, String mensaje) {
        if (!Objects.equals(esperado, actual)) {
            throw new AssertionError(mensaje + " | Esperado: " + esperado + ", Actual: " + actual);
        }
    }

    public static void afirmarCercano(double esperado, double actual, double tolerancia, String mensaje) {
        if (Double.isNaN(actual) || Math.abs(esperado - actual) > tolerancia) {
            throw new AssertionError(mensaje + " | Esperado: " + esperado + ", Actual: " + actual);
        }
    }

    public static void afirmarVerdadero(boolean condicion, String mensaje) {
        if (!condicion) {
            throw new AssertionError(mensaje);
        }
    }

    public static void afirmarFalso(boolean condicion, String mensaje) {
        if (condicion) {
            throw new AssertionError(mensaje);
        }
    }

    public static void afirmarListaCercana(List<Double> esperado, List<Double> actual, double tolerancia, String mensaje) {
        if (esperado.size() != actual.size()) {
            throw new AssertionError(mensaje + " | Tamano esperado: " + esperado.size() + ", Actual: " + actual.size());
        }
        for (int i = 0; i < esperado.size(); i++) {
            afirmarCercano(esperado.get(i), actual.get(i), tolerancia, mensaje + " (indice " + i + ")");
        }
    }

    public static void afirmarExcepcion(Class<? extends Throwable> tipoEsperado, Runnable accion, String mensaje) {
        try {
            accion.run();
        } catch (Throwable ex) {
            if (tipoEsperado.isInstance(ex)) {
                return;
            }
            throw new AssertionError(mensaje + " | Tipo esperado: " + tipoEsperado.getSimpleName()
                    + ", Obtenido: " + ex.getClass().getSimpleName());
        }
        throw new AssertionError(mensaje + " | No se lanzo excepcion " + tipoEsperado.getSimpleName());
    }
}
