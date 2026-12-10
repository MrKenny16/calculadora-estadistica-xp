package xp.estadistica;

import java.util.List;
import xp.estadistica.domain.ConjuntoDatos;
import xp.estadistica.exception.DatosInsuficientesException;
import xp.estadistica.service.CalculadoraEstadistica;

public class CalculadoraEstadisticaTest {

    private static final double TOLERANCIA = 1e-6;
    private final CalculadoraEstadistica calculadora = new CalculadoraEstadistica();

    public void pruebaCalcularMediaCorrectamente() {
        ConjuntoDatos datos = crearConjunto("10, 20, 30, 40");
        Aserciones.afirmarCercano(25.0, calculadora.calcularMedia(datos), TOLERANCIA, "Media aritmetica");
    }

    public void pruebaCalcularMedianaCantidadImpar() {
        ConjuntoDatos datos = crearConjunto("50, 10, 30, 20, 40");
        Aserciones.afirmarCercano(30.0, calculadora.calcularMediana(datos), TOLERANCIA, "Mediana impar");
    }

    public void pruebaCalcularMedianaCantidadPar() {
        ConjuntoDatos datos = crearConjunto("10, 40, 20, 30");
        Aserciones.afirmarCercano(25.0, calculadora.calcularMediana(datos), TOLERANCIA, "Mediana par");
    }

    public void pruebaCalcularModaUnimodal() {
        ConjuntoDatos datos = crearConjunto("4, 2, 4, 3, 2, 4");
        Aserciones.afirmarListaCercana(List.of(4.0), calculadora.calcularModa(datos), TOLERANCIA, "Moda unimodal");
    }

    public void pruebaCalcularModaMultimodal() {
        ConjuntoDatos datos = crearConjunto("1, 2, 2, 3, 3, 4");
        Aserciones.afirmarListaCercana(List.of(2.0, 3.0), calculadora.calcularModa(datos), TOLERANCIA, "Moda multimodal");
    }

    public void pruebaCalcularSumaMinimoYMaximo() {
        ConjuntoDatos datos = crearConjunto("-5, 10, 25, 0");
        Aserciones.afirmarCercano(30.0, calculadora.calcularSuma(datos), TOLERANCIA, "Suma");
        Aserciones.afirmarCercano(-5.0, calculadora.calcularMinimo(datos), TOLERANCIA, "Minimo");
        Aserciones.afirmarCercano(25.0, calculadora.calcularMaximo(datos), TOLERANCIA, "Maximo");
    }

    public void pruebaConjuntoVacioLanzaDatosInsuficientes() {
        ConjuntoDatos vacio = new ConjuntoDatos();
        Aserciones.afirmarExcepcion(
                DatosInsuficientesException.class,
                () -> calculadora.calcularMedia(vacio),
                "Media con conjunto vacio"
        );
        Aserciones.afirmarExcepcion(
                DatosInsuficientesException.class,
                () -> calculadora.calcularMediana(vacio),
                "Mediana con conjunto vacio"
        );
        Aserciones.afirmarExcepcion(
                DatosInsuficientesException.class,
                () -> calculadora.calcularModa(vacio),
                "Moda con conjunto vacio"
        );
    }

    private ConjuntoDatos crearConjunto(String texto) {
        ConjuntoDatos conjunto = new ConjuntoDatos();
        conjunto.cargarDesdeTexto(texto);
        return conjunto;
    }
}
