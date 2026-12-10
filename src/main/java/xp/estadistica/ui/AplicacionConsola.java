package xp.estadistica.ui;

import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Path;
import java.util.List;
import java.util.Locale;
import java.util.Scanner;
import xp.estadistica.domain.ConjuntoDatos;
import xp.estadistica.domain.ResumenEstadistico;
import xp.estadistica.domain.TipoCalculo;
import xp.estadistica.exception.DatosInsuficientesException;
import xp.estadistica.service.CalculadoraEstadistica;
import xp.estadistica.service.ExportadorReporte;
import xp.estadistica.service.FormateadorReporte;

public class AplicacionConsola {

    private static final String ARCHIVO_REPORTE_DEFECTO = "reporte_estadistico.txt";
    private static final String LINEA_DOBLE = "==================================================";
    private static final String LINEA_SIMPLE = "--------------------------------------------------";

    private final ConjuntoDatos conjuntoDatos;
    private final CalculadoraEstadistica calculadora;
    private final FormateadorReporte formateador;
    private final ExportadorReporte exportador;
    private final Scanner lector;
    private final PrintStream salida;

    public AplicacionConsola(InputStream entrada, PrintStream salida) {
        this.conjuntoDatos = new ConjuntoDatos();
        this.calculadora = new CalculadoraEstadistica();
        this.formateador = new FormateadorReporte();
        this.exportador = new ExportadorReporte();
        this.lector = new Scanner(entrada, StandardCharsets.UTF_8);
        this.salida = salida;
    }

    public void iniciar() {
        boolean ejecutando = true;
        while (ejecutando) {
            mostrarMenu();
            if (!lector.hasNextLine()) {
                break;
            }
            String opcion = lector.nextLine().trim();
            ejecutando = procesarOpcion(opcion);
        }
        salida.println("Hasta luego. Gracias por usar la Calculadora Estadistica XP.");
    }

    private void mostrarMenu() {
        salida.println();
        salida.println(LINEA_DOBLE);
        salida.println("     CALCULADORA ESTADISTICA INTERACTIVA (XP)");
        salida.println(LINEA_DOBLE);
        mostrarEstadoDatos();
        salida.println(LINEA_SIMPLE);
        salida.println("1. Ingresar nuevo conjunto de datos");
        salida.println("2. Agregar un valor al conjunto actual");
        salida.println("3. Eliminar un valor por posicion");
        salida.println("4. Cargar datos de ejemplo");
        salida.println("5. Limpiar conjunto de datos");
        salida.println("6. Calcular medidas de tendencia central");
        salida.println("7. Calcular medidas de dispersion");
        salida.println("8. Ver resumen estadistico completo y frecuencias");
        salida.println("9. Exportar reporte estadistico a archivo (.txt)");
        salida.println("0. Salir");
        salida.print("Seleccione una opcion: ");
    }

    private void mostrarEstadoDatos() {
        if (conjuntoDatos.estaVacio()) {
            salida.println("Datos actuales: [sin datos] (0 elementos)");
            return;
        }
        List<Double> valores = conjuntoDatos.obtenerValores();
        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < valores.size(); i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(String.format(Locale.US, "%.2f", valores.get(i)));
        }
        sb.append("]");
        salida.println("Datos actuales (" + valores.size() + "): " + sb);
    }

    private boolean procesarOpcion(String opcion) {
        try {
            switch (opcion) {
                case "1" -> opcionIngresarConjunto();
                case "2" -> opcionAgregarValor();
                case "3" -> opcionEliminarValor();
                case "4" -> opcionCargarEjemplo();
                case "5" -> opcionLimpiarDatos();
                case "6" -> opcionTendenciaCentral();
                case "7" -> opcionMedidasDispersion();
                case "8" -> opcionResumenCompleto();
                case "9" -> opcionExportarReporte();
                case "0" -> {
                    return false;
                }
                default -> salida.println("Opcion no valida. Ingrese un numero del 0 al 9.");
            }
        } catch (DatosInsuficientesException | IllegalArgumentException | IndexOutOfBoundsException ex) {
            salida.println("Aviso: " + ex.getMessage());
        } catch (IOException ex) {
            salida.println("Error al escribir el archivo: " + ex.getMessage());
        }
        return true;
    }

    private void opcionIngresarConjunto() {
        salida.print("Ingrese los numeros separados por coma o espacio: ");
        if (!lector.hasNextLine()) {
            return;
        }
        String texto = lector.nextLine();
        conjuntoDatos.cargarDesdeTexto(texto);
        salida.println("Conjunto cargado correctamente (" + conjuntoDatos.cantidad() + " valores).");
    }

    private void opcionAgregarValor() {
        salida.print("Ingrese el valor numerico a agregar: ");
        if (!lector.hasNextLine()) {
            return;
        }
        String texto = lector.nextLine().trim();
        double valor;
        try {
            valor = Double.parseDouble(texto);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Valor numerico invalido: " + texto);
        }
        conjuntoDatos.agregar(valor);
        salida.println("Valor agregado correctamente.");
    }

    private void opcionEliminarValor() {
        if (conjuntoDatos.estaVacio()) {
            throw new DatosInsuficientesException("No hay datos para eliminar.");
        }
        List<Double> valores = conjuntoDatos.obtenerValores();
        for (int i = 0; i < valores.size(); i++) {
            salida.println("  [" + (i + 1) + "] " + formateador.formatearNumero(valores.get(i)));
        }
        salida.print("Ingrese el numero de posicion a eliminar (1-" + valores.size() + "): ");
        if (!lector.hasNextLine()) {
            return;
        }
        String texto = lector.nextLine().trim();
        int posicion;
        try {
            posicion = Integer.parseInt(texto);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("Posicion invalida: " + texto);
        }
        double eliminado = conjuntoDatos.eliminarEn(posicion - 1);
        salida.println("Se elimino el valor: " + formateador.formatearNumero(eliminado));
    }

    private void opcionCargarEjemplo() {
        conjuntoDatos.cargarEjemplo();
        salida.println("Se cargaron " + conjuntoDatos.cantidad() + " datos de ejemplo.");
    }

    private void opcionLimpiarDatos() {
        conjuntoDatos.limpiar();
        salida.println("Conjunto de datos limpiado.");
    }

    private void opcionTendenciaCentral() {
        double media = calculadora.calcularMedia(conjuntoDatos);
        double mediana = calculadora.calcularMediana(conjuntoDatos);
        List<Double> modas = calculadora.calcularModa(conjuntoDatos);
        salida.println(LINEA_SIMPLE);
        salida.println("Media aritmetica : " + formateador.formatearNumero(media));
        salida.println("Mediana          : " + formateador.formatearNumero(mediana));
        salida.println("Moda             : " + formateador.formatearModas(modas));
        salida.println(LINEA_SIMPLE);
    }

    private void opcionMedidasDispersion() {
        double rango = calculadora.calcularRango(conjuntoDatos);
        salida.println("Seleccione el tipo de calculo:");
        salida.println("  1. Poblacional (N)");
        salida.println("  2. Muestral (N - 1)");
        salida.println("  3. Ambos");
        salida.print("Tipo: ");
        if (!lector.hasNextLine()) {
            return;
        }
        String seleccion = lector.nextLine().trim();
        salida.println(LINEA_SIMPLE);
        salida.println("Rango                           : " + formateador.formatearNumero(rango));
        switch (seleccion) {
            case "1" -> mostrarDispersionPorTipo(TipoCalculo.POBLACIONAL, "poblacional");
            case "2" -> mostrarDispersionPorTipo(TipoCalculo.MUESTRAL, "muestral");
            case "3" -> {
                mostrarDispersionPorTipo(TipoCalculo.POBLACIONAL, "poblacional");
                if (conjuntoDatos.cantidad() >= 2) {
                    mostrarDispersionPorTipo(TipoCalculo.MUESTRAL, "muestral");
                } else {
                    salida.println("Calculo muestral                : No aplica (requiere al menos 2 datos)");
                }
            }
            default -> salida.println("Tipo no valido. Use 1, 2 o 3.");
        }
        salida.println(LINEA_SIMPLE);
    }

    private void mostrarDispersionPorTipo(TipoCalculo tipo, String etiqueta) {
        double varianza = calculadora.calcularVarianza(conjuntoDatos, tipo);
        double desviacion = calculadora.calcularDesviacionEstandar(conjuntoDatos, tipo);
        salida.println(String.format(Locale.US, "%-32s: %s", "Varianza " + etiqueta, formateador.formatearNumero(varianza)));
        salida.println(String.format(Locale.US, "%-32s: %s", "Desviacion estandar " + etiqueta, formateador.formatearNumero(desviacion)));
    }

    private void opcionResumenCompleto() {
        ResumenEstadistico resumen = calculadora.generarResumen(conjuntoDatos);
        salida.print(formateador.formatearResumen(resumen));
    }

    private void opcionExportarReporte() throws IOException {
        ResumenEstadistico resumen = calculadora.generarResumen(conjuntoDatos);
        String contenido = formateador.formatearResumen(resumen);
        salida.print("Nombre de archivo destino [" + ARCHIVO_REPORTE_DEFECTO + "]: ");
        if (!lector.hasNextLine()) {
            return;
        }
        String nombre = lector.nextLine().trim();
        String destino = nombre.isEmpty() ? ARCHIVO_REPORTE_DEFECTO : nombre;
        Path rutaGuardada = exportador.exportarTexto(contenido, Path.of(destino));
        salida.println("Reporte exportado exitosamente en: " + rutaGuardada);
    }
}
