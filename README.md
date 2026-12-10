# Calculadora Estadística Interactiva XP

Aplicación interactiva de consola desarrollada en Java aplicando las prácticas de **Extreme Programming (XP)** documentadas en [`Planeación de Iteración XP.md`](Planeación%20de%20Iteración%20XP.md).

## Funcionalidades

- Ingreso interactivo de conjuntos de datos (separados por coma, punto y coma o espacios), adición, eliminación por posición, limpieza y carga de datos de ejemplo.
- Cálculo de medidas de tendencia central: **media aritmética**, **mediana** y **moda** (unimodal, multimodal o sin moda).
- Cálculo de medidas de dispersión: **rango**, **varianza** y **desviación estándar** en modalidad **poblacional (N)** y **muestral (N - 1)**.
- Resumen estadístico completo con **cuartiles (Q1, Q2, Q3)**, **rango intercuartílico (IQR)** y **tabla de frecuencias con gráfico ASCII**.
- Exportación del reporte estadístico a archivo `.txt` en UTF-8.
- Suite de **26 pruebas automatizadas** desarrolladas con **TDD (RED → GREEN → REFACTOR)** y scripts de verificación de integración continua (`ci/verificar.ps1` y `ci/verificar.sh`).
- Todo el código fuente está escrito de forma autoexplicativa y **sin comentarios**.

## Requisitos

- JDK 17 o superior (probado con OpenJDK 25).

## Compilación y ejecución

### PowerShell (Windows)

```powershell
New-Item -ItemType Directory -Force -Path out | Out-Null
$archivos = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $archivos
```

Ejecutar la aplicación interactiva:

```powershell
java -cp out xp.estadistica.Main
```

Ejecutar las pruebas automatizadas:

```powershell
java -cp out xp.estadistica.EjecutorPruebas
```

### Bash (Linux / macOS)

```bash
mkdir -p out
javac -encoding UTF-8 -d out $(find src/main/java src/test/java -name "*.java")
java -cp out xp.estadistica.Main
java -cp out xp.estadistica.EjecutorPruebas
```

## Estructura del proyecto

- `Planeación de Iteración XP.md`: Plantilla de iteración XP completada con métricas reales del proyecto.
- `src/main/java/xp/estadistica/domain/`: `ConjuntoDatos`, `ResumenEstadistico`, `TipoCalculo`.
- `src/main/java/xp/estadistica/exception/`: `DatosInsuficientesException`.
- `src/main/java/xp/estadistica/service/`: `CalculadoraEstadistica`, `FormateadorReporte`, `ExportadorReporte`.
- `src/main/java/xp/estadistica/ui/`: `AplicacionConsola`.
- `src/main/java/xp/estadistica/Main.java`: Punto de entrada interactivo.
- `src/test/java/xp/estadistica/`: Suite de pruebas automatizadas (`EjecutorPruebas`, `Aserciones`, `ConjuntoDatosTest`, `CalculadoraEstadisticaTest`, `FormateadorYExportadorTest`).
- `ci/verificar.ps1` y `ci/verificar.sh`: Scripts automatizados de compilación y pruebas para integración continua.
