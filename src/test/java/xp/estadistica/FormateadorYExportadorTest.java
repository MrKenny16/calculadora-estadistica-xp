package xp.estadistica;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import xp.estadistica.domain.ConjuntoDatos;
import xp.estadistica.domain.ResumenEstadistico;
import xp.estadistica.service.CalculadoraEstadistica;
import xp.estadistica.service.ExportadorReporte;
import xp.estadistica.service.FormateadorReporte;
import xp.estadistica.ui.AplicacionConsola;

public class FormateadorYExportadorTest {

    private static final double TOLERANCIA = 1e-6;
    private final CalculadoraEstadistica calculadora = new CalculadoraEstadistica();
    private final FormateadorReporte formateador = new FormateadorReporte();
    private final ExportadorReporte exportador = new ExportadorReporte();

    public void pruebaCalcularCuartilesYRangoIntercuartilico() {
        ConjuntoDatos datos = new ConjuntoDatos();
        datos.cargarDesdeTexto("6, 7, 15, 36, 39, 40, 41, 42, 43, 47, 49");
        double[] cuartiles = calculadora.calcularCuartiles(datos);
        Aserciones.afirmarCercano(15.0, cuartiles[0], TOLERANCIA, "Cuartil Q1");
        Aserciones.afirmarCercano(40.0, cuartiles[1], TOLERANCIA, "Cuartil Q2");
        Aserciones.afirmarCercano(43.0, cuartiles[2], TOLERANCIA, "Cuartil Q3");
        Aserciones.afirmarCercano(28.0, calculadora.calcularRangoIntercuartilico(datos), TOLERANCIA, "IQR");
    }

    public void pruebaGenerarResumenConUnDatoDejaMuestralNulo() {
        ConjuntoDatos datos = new ConjuntoDatos();
        datos.agregar(10.0);
        ResumenEstadistico resumen = calculadora.generarResumen(datos);
        Aserciones.afirmarVerdadero(resumen != null, "Resumen no debe ser nulo");
        Aserciones.afirmarIgual(1, resumen.cantidad(), "Cantidad en resumen");
        Aserciones.afirmarIgual(null, resumen.varianzaMuestral(), "Varianza muestral nula con 1 dato");
        Aserciones.afirmarIgual(null, resumen.desviacionMuestral(), "Desviacion muestral nula con 1 dato");
    }

    public void pruebaFormatearResumenIncluyeSeccionesPrincipales() {
        ConjuntoDatos datos = new ConjuntoDatos();
        datos.cargarEjemplo();
        ResumenEstadistico resumen = calculadora.generarResumen(datos);
        String reporte = formateador.formatearResumen(resumen);
        Aserciones.afirmarVerdadero(reporte.contains("RESUMEN ESTADISTICO"), "Debe contener titulo");
        Aserciones.afirmarVerdadero(reporte.contains("Media"), "Debe contener media");
        Aserciones.afirmarVerdadero(reporte.contains("Desviacion estandar"), "Debe contener desviacion");
        Aserciones.afirmarVerdadero(reporte.contains("TABLA DE FRECUENCIAS"), "Debe contener frecuencias");
    }

    public void pruebaExportarReporteCreaArchivoConContenido() throws Exception {
        ConjuntoDatos datos = new ConjuntoDatos();
        datos.cargarDesdeTexto("10, 20, 20, 30");
        String reporte = formateador.formatearResumen(calculadora.generarResumen(datos));
        Path archivoTemporal = Files.createTempFile("reporte_xp_", ".txt");
        try {
            exportador.exportarTexto(reporte, archivoTemporal);
            String leido = Files.readString(archivoTemporal, StandardCharsets.UTF_8);
            Aserciones.afirmarFalso(leido.isEmpty(), "El archivo exportado no debe estar vacio");
            Aserciones.afirmarIgual(reporte, leido, "Contenido exportado debe coincidir");
        } finally {
            Files.deleteIfExists(archivoTemporal);
        }
    }

    public void pruebaFlujoInteractivoConsola() {
        String entradas = String.join(System.lineSeparator(), "1", "10, 20, 30", "6", "7", "3", "8", "0")
                + System.lineSeparator();
        ByteArrayInputStream entrada = new ByteArrayInputStream(entradas.getBytes(StandardCharsets.UTF_8));
        ByteArrayOutputStream bufferSalida = new ByteArrayOutputStream();
        PrintStream salida = new PrintStream(bufferSalida, true, StandardCharsets.UTF_8);

        AplicacionConsola app = new AplicacionConsola(entrada, salida);
        app.iniciar();

        String texto = bufferSalida.toString(StandardCharsets.UTF_8);
        Aserciones.afirmarVerdadero(texto.contains("Media aritmetica"), "Debe mostrar media");
        Aserciones.afirmarVerdadero(texto.contains("Desviacion estandar"), "Debe mostrar desviacion");
        Aserciones.afirmarVerdadero(texto.contains("RESUMEN ESTADISTICO"), "Debe mostrar resumen");
        Aserciones.afirmarVerdadero(texto.contains("Hasta luego"), "Debe despedirse al salir");
    }
}
