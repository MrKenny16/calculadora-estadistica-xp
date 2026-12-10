package xp.estadistica.service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

public class ExportadorReporte {

    public Path exportarTexto(String contenido, Path rutaDestino) throws IOException {
        if (contenido == null || contenido.isEmpty()) {
            throw new IllegalArgumentException("El contenido del reporte no puede estar vacio.");
        }
        if (rutaDestino == null) {
            throw new IllegalArgumentException("La ruta de destino no puede ser nula.");
        }
        Path padre = rutaDestino.toAbsolutePath().getParent();
        if (padre != null && !Files.exists(padre)) {
            Files.createDirectories(padre);
        }
        Files.writeString(rutaDestino, contenido, StandardCharsets.UTF_8);
        return rutaDestino.toAbsolutePath();
    }
}
