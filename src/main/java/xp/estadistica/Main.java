package xp.estadistica;

import xp.estadistica.ui.AplicacionConsola;

public final class Main {

    private Main() {
    }

    public static void main(String[] args) {
        AplicacionConsola aplicacion = new AplicacionConsola(System.in, System.out);
        aplicacion.iniciar();
    }
}
