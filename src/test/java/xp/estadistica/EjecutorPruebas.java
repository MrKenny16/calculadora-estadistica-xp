package xp.estadistica;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public final class EjecutorPruebas {

    private static final List<Class<?>> CLASES_PRUEBA = List.of(
            ConjuntoDatosTest.class,
            CalculadoraEstadisticaTest.class,
            FormateadorYExportadorTest.class
    );

    private EjecutorPruebas() {
    }

    public static void main(String[] args) {
        int total = 0;
        int exitosas = 0;
        int fallidas = 0;

        for (Class<?> clasePrueba : CLASES_PRUEBA) {
            Method[] metodos = clasePrueba.getDeclaredMethods();
            Arrays.sort(metodos, Comparator.comparing(Method::getName));
            for (Method metodo : metodos) {
                if (!metodo.getName().startsWith("prueba")) {
                    continue;
                }
                total++;
                try {
                    Object instancia = clasePrueba.getDeclaredConstructor().newInstance();
                    metodo.invoke(instancia);
                    exitosas++;
                    System.out.println("[OK]   " + clasePrueba.getSimpleName() + "." + metodo.getName());
                } catch (InvocationTargetException ex) {
                    fallidas++;
                    Throwable causa = ex.getCause() != null ? ex.getCause() : ex;
                    System.out.println("[FAIL] " + clasePrueba.getSimpleName() + "." + metodo.getName()
                            + " -> " + causa.getMessage());
                } catch (Exception ex) {
                    fallidas++;
                    System.out.println("[FAIL] " + clasePrueba.getSimpleName() + "." + metodo.getName()
                            + " -> " + ex.getMessage());
                }
            }
        }

        System.out.println("==================================================");
        System.out.println("Total: " + total + " | Exitosas: " + exitosas + " | Fallidas: " + fallidas);
        System.out.println("==================================================");

        if (fallidas > 0) {
            System.exit(1);
        }
    }
}
