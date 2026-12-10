package xp.estadistica;

import java.util.List;
import xp.estadistica.domain.ConjuntoDatos;

public class ConjuntoDatosTest {

    private static final double TOLERANCIA = 1e-9;

    public void pruebaAgregarValoresIncrementaCantidad() {
        ConjuntoDatos conjunto = new ConjuntoDatos();
        conjunto.agregar(10.0);
        conjunto.agregar(20.5);
        Aserciones.afirmarIgual(2, conjunto.cantidad(), "Debe contener dos valores");
        Aserciones.afirmarFalso(conjunto.estaVacio(), "No debe estar vacio");
        Aserciones.afirmarListaCercana(List.of(10.0, 20.5), conjunto.obtenerValores(), TOLERANCIA, "Valores almacenados");
    }

    public void pruebaCargarDesdeTextoConComasYEspacios() {
        ConjuntoDatos conjunto = new ConjuntoDatos();
        conjunto.cargarDesdeTexto("12, 15.5;  -3.2   8");
        Aserciones.afirmarIgual(4, conjunto.cantidad(), "Debe parsear cuatro numeros");
        Aserciones.afirmarListaCercana(List.of(12.0, 15.5, -3.2, 8.0), conjunto.obtenerValores(), TOLERANCIA, "Orden de ingreso");
    }

    public void pruebaCargarDesdeTextoInvalidoLanzaExcepcion() {
        ConjuntoDatos conjunto = new ConjuntoDatos();
        Aserciones.afirmarExcepcion(
                IllegalArgumentException.class,
                () -> conjunto.cargarDesdeTexto("10, abc, 20"),
                "Debe rechazar texto no numerico"
        );
    }

    public void pruebaCargarDesdeTextoVacioLanzaExcepcion() {
        ConjuntoDatos conjunto = new ConjuntoDatos();
        Aserciones.afirmarExcepcion(
                IllegalArgumentException.class,
                () -> conjunto.cargarDesdeTexto("   ,  "),
                "Debe rechazar entrada vacia"
        );
    }

    public void pruebaRechazarValoresNoFinitos() {
        ConjuntoDatos conjunto = new ConjuntoDatos();
        Aserciones.afirmarExcepcion(
                IllegalArgumentException.class,
                () -> conjunto.agregar(Double.NaN),
                "Debe rechazar NaN"
        );
        Aserciones.afirmarExcepcion(
                IllegalArgumentException.class,
                () -> conjunto.agregar(Double.POSITIVE_INFINITY),
                "Debe rechazar infinito"
        );
    }

    public void pruebaEliminarYLimpiarValores() {
        ConjuntoDatos conjunto = new ConjuntoDatos();
        conjunto.cargarDesdeTexto("5 10 15");
        double eliminado = conjunto.eliminarEn(1);
        Aserciones.afirmarCercano(10.0, eliminado, TOLERANCIA, "Valor eliminado");
        Aserciones.afirmarListaCercana(List.of(5.0, 15.0), conjunto.obtenerValores(), TOLERANCIA, "Valores restantes");
        conjunto.limpiar();
        Aserciones.afirmarVerdadero(conjunto.estaVacio(), "Debe quedar vacio tras limpiar");
    }

    public void pruebaObtenerOrdenadosSinModificarOriginal() {
        ConjuntoDatos conjunto = new ConjuntoDatos();
        conjunto.cargarDesdeTexto("30 10 20");
        Aserciones.afirmarListaCercana(List.of(10.0, 20.0, 30.0), conjunto.obtenerOrdenados(), TOLERANCIA, "Lista ordenada");
        Aserciones.afirmarListaCercana(List.of(30.0, 10.0, 20.0), conjunto.obtenerValores(), TOLERANCIA, "Original intacta");
    }

    public void pruebaCargarEjemploCargaDatosValidos() {
        ConjuntoDatos conjunto = new ConjuntoDatos();
        conjunto.cargarEjemplo();
        Aserciones.afirmarVerdadero(conjunto.cantidad() >= 5, "Debe cargar datos de ejemplo");
    }
}
