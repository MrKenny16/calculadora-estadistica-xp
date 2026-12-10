package xp.estadistica;

import java.util.List;
import xp.estadistica.domain.ConjuntoDatos;
import xp.estadistica.domain.TipoCalculo;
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

    public void pruebaCalcularModaSinRepeticionesDevuelveVacio() {
        ConjuntoDatos datos = crearConjunto("10, 20, 30, 40");
        Aserciones.afirmarVerdadero(calculadora.calcularModa(datos).isEmpty(), "Sin repeticiones no existe moda");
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

    public void pruebaCalcularRangoCorrectamente() {
        ConjuntoDatos datos = crearConjunto("10, 2, 38, 23, 38, 23, 21");
        Aserciones.afirmarCercano(36.0, calculadora.calcularRango(datos), TOLERANCIA, "Rango");
    }

    public void pruebaCalcularVarianzaPoblacionalYMuestral() {
        ConjuntoDatos datos = crearConjunto("2, 4, 4, 4, 5, 5, 7, 9");
        Aserciones.afirmarCercano(4.0, calculadora.calcularVarianza(datos, TipoCalculo.POBLACIONAL), TOLERANCIA, "Varianza poblacional");
        Aserciones.afirmarCercano(32.0 / 7.0, calculadora.calcularVarianza(datos, TipoCalculo.MUESTRAL), TOLERANCIA, "Varianza muestral");
    }

    public void pruebaCalcularDesviacionEstandarPoblacionalYMuestral() {
        ConjuntoDatos datos = crearConjunto("2, 4, 4, 4, 5, 5, 7, 9");
        Aserciones.afirmarCercano(2.0, calculadora.calcularDesviacionEstandar(datos, TipoCalculo.POBLACIONAL), TOLERANCIA, "Desviacion poblacional");
        Aserciones.afirmarCercano(Math.sqrt(32.0 / 7.0), calculadora.calcularDesviacionEstandar(datos, TipoCalculo.MUESTRAL), TOLERANCIA, "Desviacion muestral");
    }

    public void pruebaVarianzaMuestralConUnSoloDatoLanzaExcepcion() {
        ConjuntoDatos unDato = crearConjunto("42");
        Aserciones.afirmarExcepcion(
                DatosInsuficientesException.class,
                () -> calculadora.calcularVarianza(unDato, TipoCalculo.MUESTRAL),
                "Varianza muestral requiere al menos 2 datos"
        );
    }

    public void pruebaDesviacionEstandarConValoresIdenticosEsCero() {
        ConjuntoDatos constantes = crearConjunto("7, 7, 7, 7");
        Aserciones.afirmarCercano(0.0, calculadora.calcularDesviacionEstandar(constantes, TipoCalculo.POBLACIONAL), TOLERANCIA, "Desviacion cero poblacional");
        Aserciones.afirmarCercano(0.0, calculadora.calcularDesviacionEstandar(constantes, TipoCalculo.MUESTRAL), TOLERANCIA, "Desviacion cero muestral");
    }

    private ConjuntoDatos crearConjunto(String texto) {
        ConjuntoDatos conjunto = new ConjuntoDatos();
        conjunto.cargarDesdeTexto(texto);
        return conjunto;
    }
}
