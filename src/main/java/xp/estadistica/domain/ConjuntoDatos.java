package xp.estadistica.domain;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ConjuntoDatos {

    private static final String PATRON_SEPARADORES = "[,;\\s]+";
    private static final List<Double> DATOS_EJEMPLO = List.of(
            12.0, 15.0, 15.0, 18.0, 20.0, 22.0, 22.0, 25.0, 28.0, 30.0
    );

    private final List<Double> valores = new ArrayList<>();

    public void agregar(double valor) {
        validarNumeroFinito(valor);
        valores.add(valor);
    }

    public void cargarDesdeTexto(String entrada) {
        List<Double> nuevosValores = parsearEntradaNumerica(entrada);
        valores.clear();
        valores.addAll(nuevosValores);
    }

    public double eliminarEn(int indice) {
        if (indice < 0 || indice >= valores.size()) {
            throw new IndexOutOfBoundsException("Posicion fuera de rango: " + indice);
        }
        return valores.remove(indice);
    }

    public void limpiar() {
        valores.clear();
    }

    public void cargarEjemplo() {
        valores.clear();
        valores.addAll(DATOS_EJEMPLO);
    }

    public List<Double> obtenerValores() {
        return Collections.unmodifiableList(new ArrayList<>(valores));
    }

    public List<Double> obtenerOrdenados() {
        List<Double> ordenados = new ArrayList<>(valores);
        Collections.sort(ordenados);
        return Collections.unmodifiableList(ordenados);
    }

    public int cantidad() {
        return valores.size();
    }

    public boolean estaVacio() {
        return valores.isEmpty();
    }

    private List<Double> parsearEntradaNumerica(String entrada) {
        if (entrada == null || entrada.trim().isEmpty()) {
            throw new IllegalArgumentException("La entrada no puede estar vacia.");
        }
        String[] fragmentos = entrada.trim().split(PATRON_SEPARADORES);
        List<Double> resultado = new ArrayList<>();
        for (String fragmento : fragmentos) {
            if (fragmento.isEmpty()) {
                continue;
            }
            double valor = convertirADouble(fragmento);
            validarNumeroFinito(valor);
            resultado.add(valor);
        }
        if (resultado.isEmpty()) {
            throw new IllegalArgumentException("No se encontraron valores numericos validos.");
        }
        return resultado;
    }

    private double convertirADouble(String texto) {
        try {
            return Double.parseDouble(texto);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Valor numerico invalido: " + texto);
        }
    }

    private void validarNumeroFinito(double valor) {
        if (!Double.isFinite(valor)) {
            throw new IllegalArgumentException("El valor debe ser un numero finito.");
        }
    }
}
