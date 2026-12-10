# Plantilla para la Planeación de una Iteración con Extreme Programming (XP)

## 1. Datos generales de la iteración

**Proyecto:** Calculadora Estadística Interactiva XP (`calculadora-estadistica-xp`)

**Equipo:** Equipo XP Estadística

**Número de iteración:** Iteración 1

**Fecha de inicio:** 05/12/2026

**Fecha de término:** 09/12/2026

**Duración de la iteración:** 5 días hábiles (1 semana)

**Cliente / Product Owner:** Usuario solicitante del sistema estadístico interactivo

**Integrantes del equipo:**

| Integrante | Rol o responsabilidad principal |
|---|---|
| Kennay Montijo | Desarrollador Java / Coach XP / Integración y control de versiones |
| Sofía Ramírez | Desarrolladora Java / Diseño de pruebas TDD (Dominio y cálculos) |
| Diego Morales | Desarrollador Java / Interfaz interactiva de consola y exportación |
| Valeria Castro | QA / Revisión de criterios de aceptación y pruebas de regresión |

---

## 2. Objetivo de la iteración

Describir brevemente qué se espera conseguir al finalizar la iteración.

**Objetivo:**

Entregar una aplicación Java interactiva de consola, funcional y verificada mediante pruebas automatizadas bajo TDD, que permita al usuario capturar y editar conjuntos de datos numéricos, calcular medidas de tendencia central, dispersión (poblacional y muestral) y posición (cuartiles e IQR), visualizar una tabla de frecuencias con gráfico en texto y exportar el reporte estadístico completo a un archivo `.txt`.

El objetivo debe expresar un resultado verificable y estar relacionado con la entrega de software funcional.

---

## 3. Situación actual del proyecto

### Funcionalidades disponibles al inicio de la iteración

- Proyecto nuevo desde cero (sin código fuente previo).
- Entorno Java (OpenJDK 25) y repositorio Git local inicializado en la rama `main`.
- Plantilla de planeación XP disponible para guiar la iteración.

### Problemas o restricciones conocidas

- El cliente requiere que todo el código fuente esté estrictamente **sin comentarios**, por lo que la legibilidad debe garantizarse mediante nombres autoexplicativos y métodos cortos.
- La aplicación debe ejecutarse sin dependencias externas de compilación ni librerías de terceros, facilitando su compilación directa con `javac` y `java`.
- La entrada del usuario por consola puede contener espacios irregulares, separadores mixtos o texto no numérico que deben manejarse sin interrumpir la ejecución.

### Deuda técnica identificada

- Sin deuda técnica previa al tratarse de la Iteración 1; se prevé mantener bajo acoplamiento desde el inicio separando dominio, servicios, excepciones e interfaz de usuario.

---

# 4. Historias de usuario candidatas

Registrar las historias de usuario consideradas para la iteración.

| ID | Historia de usuario | Prioridad | Estimación | Dependencias |
|---|---|---|---:|---|
| HU-01 | Como usuario quiero ingresar, editar y administrar un conjunto de datos numéricos de forma interactiva para preparar mis muestras antes de analizarlas | Alta | 3 | Ninguna |
| HU-02 | Como usuario quiero calcular la media aritmética, mediana y moda de mis datos para conocer las medidas de tendencia central | Alta | 3 | HU-01 |
| HU-03 | Como usuario quiero calcular la varianza, la desviación estándar (muestral y poblacional) y el rango para medir la dispersión de mis datos | Alta | 5 | HU-02 |
| HU-04 | Como usuario quiero consultar un resumen estadístico completo con cuartiles, tabla de frecuencias y opción de exportar el reporte a archivo para documentar mis resultados | Media | 3 | HU-02, HU-03 |
| HU-05 | Como usuario quiero importar datos desde archivos CSV externos y calcular correlación lineal entre dos variables para realizar análisis bivariados | Baja | 5 | HU-01 |

---

# 5. Selección de historias para la iteración

Después de considerar prioridad, esfuerzo, riesgo y capacidad del equipo, seleccionar las historias que se implementarán.

| ID | Historia | Prioridad | Estimación | Seleccionada |
|---|---|---|---:|:---:|
| HU-01 | Gestión interactiva del conjunto de datos numéricos | Alta | 3 | ☑ |
| HU-02 | Cálculo de medidas de tendencia central (media, mediana y moda) | Alta | 3 | ☑ |
| HU-03 | Cálculo de medidas de dispersión (rango, varianza y desviación estándar) | Alta | 5 | ☑ |
| HU-04 | Resumen estadístico completo, cuartiles, frecuencias, consola y exportación | Media | 3 | ☑ |
| HU-05 | Importación desde CSV y correlación lineal entre dos variables | Baja | 5 | ☐ |

### Capacidad estimada del equipo

**Capacidad disponible:** 15 puntos de historia (5 días hábiles)

**Esfuerzo total comprometido:** 14 puntos de historia

¿El trabajo comprometido corresponde razonablemente con la capacidad del equipo?

☑ Sí  
☐ No

**Justificación:**

Las historias HU-01 a HU-04 suman 14 puntos sobre una capacidad de 15 puntos, dejando un margen controlado de 1 punto para refactoring, corrección de defectos descubiertos en pruebas y atención a cambios menores del cliente. HU-05 se pospone a la Iteración 2 al ser de menor prioridad y no bloquear el núcleo funcional entregable.

---

# 6. Detalle de historias de usuario

## Historia HU-01

### Historia

**Como** usuario de la calculadora estadística

**quiero** ingresar, agregar, eliminar, limpiar y cargar ejemplos de datos numéricos

**para** preparar y validar mis muestras antes de calcular estadísticas.

### Criterios de aceptación

1. Se pueden cargar múltiples valores separados por coma, punto y coma o espacios.
2. Se pueden agregar valores individuales, eliminar por posición, cargar un conjunto de ejemplo y limpiar el conjunto.
3. Si se ingresa texto no numérico, entrada vacía o valores no finitos (`NaN`, infinito), se lanza `IllegalArgumentException` sin corromper los datos previos.
4. La obtención de datos ordenados no altera el orden original almacenado.

### Casos de prueba iniciales

| Caso | Entrada / Condición | Resultado esperado |
|---|---|---|
| CP-01 | `"12, 15.5; -3.2 8"` | Se almacenan 4 valores `[12.0, 15.5, -3.2, 8.0]` |
| CP-02 | `"10, abc, 20"` | Se lanza `IllegalArgumentException` |
| CP-03 | `agregar(Double.NaN)` | Se lanza `IllegalArgumentException` |
| CP-04 | `eliminarEn(1)` en `[5, 10, 15]` | Devuelve `10.0` y deja `[5.0, 15.0]` |

### Tareas técnicas

| ID | Tarea | Responsable / Pareja | Estado |
|---|---|---|---|
| T-01 | Crear `DatosInsuficientesException` y pruebas unitarias en `ConjuntoDatosTest` | Kennay / Sofía | Terminada |
| T-02 | Implementar `ConjuntoDatos` con parseo y validaciones | Kennay / Sofía | Terminada |
| T-03 | Refactorizar el parseo atómico de cadenas numéricas | Sofía / Valeria | Terminada |

### Consideraciones técnicas

Retornar copias inmodificables desde `obtenerValores()` y `obtenerOrdenados()` para proteger la encapsulación del dominio.

---

## Historia HU-02

### Historia

**Como** usuario de la calculadora estadística

**quiero** calcular la media aritmética, mediana, moda, suma, mínimo y máximo

**para** conocer las medidas de tendencia central y extremos de mi conjunto de datos.

### Criterios de aceptación

1. La media aritmética se calcula correctamente para números positivos, negativos y decimales.
2. La mediana funciona tanto para conjuntos con cantidad impar como par de elementos.
3. La moda identifica casos unimodales, multimodales y devuelve lista vacía cuando ningún valor se repite.
4. Con conjunto vacío se lanza `DatosInsuficientesException`.

### Casos de prueba iniciales

| Caso | Entrada / Condición | Resultado esperado |
|---|---|---|
| CP-05 | `[10, 20, 30, 40]` | Media = `25.0`, Mediana = `25.0`, Moda = `[]` |
| CP-06 | `[50, 10, 30, 20, 40]` | Mediana = `30.0` |
| CP-07 | `[1, 2, 2, 3, 3, 4]` | Moda = `[2.0, 3.0]` |
| CP-08 | Conjunto vacío `[]` | Se lanza `DatosInsuficientesException` |

### Tareas técnicas

| ID | Tarea | Responsable / Pareja | Estado |
|---|---|---|---|
| T-04 | Escribir pruebas unitarias de tendencia central en `CalculadoraEstadisticaTest` | Sofía / Kennay | Terminada |
| T-05 | Implementar suma, mínimo, máximo, media, mediana, moda y frecuencias | Sofía / Kennay | Terminada |
| T-06 | Corregir caso borde de moda cuando todos los valores tienen frecuencia 1 | Kennay / Valeria | Terminada |

### Consideraciones técnicas

Utilizar `TreeMap` en la tabla de frecuencias para garantizar orden ascendente determinista de valores y modas.

---

## Historia HU-03

### Historia

**Como** usuario de la calculadora estadística

**quiero** calcular el rango, la varianza y la desviación estándar en modalidad poblacional y muestral

**para** analizar la dispersión de mis datos según corresponda a población o muestra.

### Criterios de aceptación

1. El rango equivale a `máximo - mínimo`.
2. La varianza y desviación estándar poblacional dividen entre `N`.
3. La varianza y desviación estándar muestral dividen entre `N - 1` y requieren al menos 2 datos.
4. Si se solicita cálculo muestral con menos de 2 datos, se lanza `DatosInsuficientesException`.

### Casos de prueba iniciales

| Caso | Entrada / Condición | Resultado esperado |
|---|---|---|
| CP-09 | `[2, 4, 4, 4, 5, 5, 7, 9]` (Poblacional) | Varianza = `4.0`, Desviación estándar = `2.0` |
| CP-10 | `[2, 4, 4, 4, 5, 5, 7, 9]` (Muestral) | Varianza = `4.571429`, Desviación estándar = `2.138090` |
| CP-11 | `[42]` (Muestral) | Se lanza `DatosInsuficientesException` |
| CP-12 | `[7, 7, 7, 7]` | Desviación estándar = `0.0` |

### Tareas técnicas

| ID | Tarea | Responsable / Pareja | Estado |
|---|---|---|---|
| T-07 | Crear enumeración `TipoCalculo` y pruebas de dispersión | Kennay / Diego | Terminada |
| T-08 | Implementar `calcularRango`, `calcularVarianza` y `calcularDesviacionEstandar` | Kennay / Diego | Terminada |
| T-09 | Extraer método privado `calcularSumaCuadradosDesviaciones` para evitar duplicación | Diego / Sofía | Terminada |

### Consideraciones técnicas

Usar constantes `MINIMO_DATOS_BASICO = 1` y `MINIMO_DATOS_MUESTRAL = 2` y reutilizar `calcularVarianza` dentro de `calcularDesviacionEstandar`.

---

## Historia HU-04

### Historia

**Como** usuario de la calculadora estadística

**quiero** interactuar mediante un menú de consola, consultar un resumen estadístico completo con cuartiles y frecuencias, y exportar el reporte a `.txt`

**para** operar el sistema cómodamente y conservar mis resultados.

### Criterios de aceptación

1. El menú interactivo en consola permite realizar todas las operaciones y maneja errores sin cerrar la aplicación.
2. El resumen incluye medidas de tendencia central, dispersión, cuartiles (Q1, Q2, Q3), IQR y tabla de frecuencias con barras en texto.
3. Cuando solo existe 1 dato, el resumen muestra `No aplica (requiere al menos 2 datos)` en las métricas muestrales.
4. La exportación crea el archivo `.txt` en codificación UTF-8 con el contenido exacto del reporte.

### Casos de prueba iniciales

| Caso | Entrada / Condición | Resultado esperado |
|---|---|---|
| CP-13 | `[6, 7, 15, 36, 39, 40, 41, 42, 43, 47, 49]` | Q1 = `15.0`, Q2 = `40.0`, Q3 = `43.0`, IQR = `28.0` |
| CP-14 | Resumen con 1 dato `[10]` | `varianzaMuestral == null`, `desviacionMuestral == null` |
| CP-15 | Exportación a archivo temporal `.txt` | El archivo existe y coincide exactamente con el reporte formateado |
| CP-16 | Flujo interactivo completo por `InputStream` | Muestra media, desviación, resumen y mensaje de despedida |

### Tareas técnicas

| ID | Tarea | Responsable / Pareja | Estado |
|---|---|---|---|
| T-10 | Crear `ResumenEstadistico`, `FormateadorReporte`, `ExportadorReporte` y `FormateadorYExportadorTest` | Diego / Valeria | Terminada |
| T-11 | Implementar cálculo de cuartiles, IQR y generación de resumen en `CalculadoraEstadistica` | Kennay / Diego | Terminada |
| T-12 | Implementar interfaz interactiva en `AplicacionConsola` y punto de entrada `Main` | Diego / Kennay | Terminada |

### Consideraciones técnicas

Inyectar `InputStream` y `PrintStream` en `AplicacionConsola` para permitir pruebas automatizadas de extremo a extremo sin intervención manual.

---

# 7. Planeación de Test-Driven Development (TDD)

Para cada funcionalidad importante, definir al menos los primeros casos de prueba antes de implementar el código.

| Historia | Prueba | Comportamiento esperado | Estado |
|---|---|---|---|
| HU-01 | `ConjuntoDatosTest` (8 pruebas) | Parseo con separadores mixtos, rechazo de entradas inválidas/no finitas, eliminación e inmutabilidad | ☑ RED ☑ GREEN ☑ REFACTOR |
| HU-02 | `CalculadoraEstadisticaTest` tendencia central (8 pruebas) | Media, mediana par/impar, moda unimodal/multimodal/sin repeticiones y validación de vacío | ☑ RED ☑ GREEN ☑ REFACTOR |
| HU-03 | `CalculadoraEstadisticaTest` dispersión (5 pruebas) | Rango, varianza y desviación poblacional/muestral y validación de mínimo 2 datos | ☑ RED ☑ GREEN ☑ REFACTOR |
| HU-04 | `FormateadorYExportadorTest` (5 pruebas) | Cuartiles, IQR, resumen con 1 dato, formateo, exportación `.txt` y flujo interactivo de consola | ☑ RED ☑ GREEN ☑ REFACTOR |

### Ciclo esperado

**RED → GREEN → REFACTOR**

**RED:** escribir una prueba que inicialmente falle.

**GREEN:** implementar el código mínimo necesario para hacer pasar la prueba.

**REFACTOR:** mejorar el diseño del código sin modificar su comportamiento.

---

# 8. Planeación de Pair Programming

Definir las parejas iniciales.

| Pareja | Driver | Navigator | Historia / tarea |
|---|---|---|---|
| 1 | Kennay Montijo | Sofía Ramírez | HU-01 Gestión del conjunto de datos y validaciones |
| 2 | Sofía Ramírez | Kennay Montijo | HU-02 Tendencia central y HU-03 Medidas de dispersión |
| 3 | Diego Morales | Valeria Castro | HU-04 Formateador, exportador y menú interactivo de consola |

### Frecuencia de cambio de roles

Cada **25** minutos (técnica Pomodoro / Ping-Pong TDD).

### Frecuencia de rotación de parejas

Cada **1** día hábil (al finalizar cada historia integrada en `main`).

---

# 9. Estándares de codificación

Durante la iteración el equipo utilizará los siguientes estándares:

☑ Convenciones de nomenclatura

☑ Formato e indentación uniforme

☑ Métodos con una responsabilidad claramente definida

☑ Evitar duplicación

☑ Uso de constantes para valores significativos

☑ Manejo adecuado de excepciones

☐ Documentación mediante Javadoc cuando corresponda *(desactivado por requerimiento explícito del cliente de código 100% libre de comentarios)*

☑ Pruebas automatizadas

☑ Estándar de commits

### Reglas adicionales

1. Todo el código fuente (`.java`, `.ps1`, `.sh`, `.gitignore`) debe permanecer **estrictamente sin comentarios**, priorizando nombres descriptivos de clases, métodos, constantes y variables.
2. Compilación estricta en UTF-8 (`javac -encoding UTF-8`) sin advertencias ni dependencias externas.
3. Toda nueva funcionalidad o corrección de defecto debe incluir al menos una prueba automatizada en `src/test/java`.

---

# 10. Estrategia de control de versiones

**Repositorio:** `https://github.com/MrKenny16/calculadora-estadistica-xp`

**Rama principal:** `main`

### Convención para ramas

Ejemplo:

`feature/nombre-funcionalidad` (`feature/gestion-conjunto-datos`, `feature/tendencia-central`, `feature/medidas-dispersion`, `feature/resumen-exportacion-consola`)

`fix/nombre-error` (`fix/manejo-moda-sin-repeticion`)

### Convención para mensajes de commit

Los commits deberán:

- representar cambios pequeños y coherentes;
- utilizar mensajes descriptivos;
- evitar mezclar funcionalidades no relacionadas.

Ejemplo:

`Agregar calculo de desviacion estandar varianza y rango`

---

# 11. Integración continua

Definir qué deberá verificarse antes de integrar cambios.

☑ El proyecto compila correctamente.

☑ Todas las pruebas automatizadas pasan.

☑ No se introducen errores conocidos.

☑ El código cumple los estándares establecidos.

☑ Se realizó revisión de código.

☑ La nueva funcionalidad satisface sus criterios de aceptación.

### Frecuencia de integración

Integración continua en `main` al finalizar cada historia o corrección (al menos una integración por día hábil), respaldada por los scripts automatizados de verificación (`ci/verificar.ps1` y `ci/verificar.sh`).

---

# 12. Refactoring previsto

Registrar áreas del código que podrían requerir mejora durante la iteración.

| Componente | Problema identificado | Refactoring propuesto | Prioridad |
|---|---|---|---|
| `ConjuntoDatos` | Riesgo de mezclar parseo de texto con almacenamiento y corromper estado en errores | Extraer `parsearEntradaNumerica`, `convertirADouble` y `validarNumeroFinito` con actualización atómica | Alta |
| `CalculadoraEstadistica` | Duplicación de la suma de desviaciones cuadráticas entre varianza poblacional y muestral | Unificar cálculo en método privado `calcularSumaCuadradosDesviaciones` | Alta |
| `AplicacionConsola` | Mezcla entre lógica de presentación del reporte y lectura de menú | Delegar el formateo del reporte y tabla de frecuencias a `FormateadorReporte` y la escritura a `ExportadorReporte` | Media |

La refactorización deberá realizarse manteniendo exitosas las pruebas automatizadas.

---

# 13. Riesgos de la iteración

| Riesgo | Probabilidad | Impacto | Acción preventiva |
|---|---|---|---|
| Entradas mal formadas por el usuario en consola que cierren el programa | Alta | Medio | Validar entradas en `ConjuntoDatos` y `AplicacionConsola` capturando excepciones de formato y rango |
| División por cero o errores en varianza muestral con 1 solo dato | Media | Alto | Validar tamaño mínimo (`MINIMO_DATOS_MUESTRAL = 2`) y lanzar `DatosInsuficientesException` |
| Confusión al leer código sin comentarios | Media | Bajo | Aplicar nombres autoexplicativos, métodos cortos con SRP y pruebas unitarias claras como especificación viva |

---

# 14. Seguimiento diario

| Día | Trabajo realizado | Problemas encontrados | Próximo trabajo |
|---|---|---|---|
| 1 | Configuración inicial del proyecto, runner de pruebas (`Aserciones`, `EjecutorPruebas`), flujo CI y desarrollo completo de HU-01 (`ConjuntoDatos`) | Manejo de múltiples separadores consecutivos en texto de entrada | Iniciar HU-02 (tendencia central) con TDD |
| 2 | Implementación completa de HU-02 (`calcularMedia`, `calcularMediana`, `calcularModa`, `calcularTablaFrecuencias`) e integración en `main` | Necesidad de no alterar el orden original al calcular mediana | Iniciar HU-03 (medidas de dispersión) |
| 3 | Implementación de HU-03 (`TipoCalculo`, rango, varianza y desviación estándar poblacional y muestral) y refactoring de suma cuadrática | El cliente solicitó ofrecer simultáneamente cálculo poblacional y muestral | Iniciar HU-04 (cuartiles, resumen, consola interactiva y exportación) |
| 4 | Implementación de HU-04 (`ResumenEstadistico`, `FormateadorReporte`, `ExportadorReporte`, `AplicacionConsola`, `Main`) y prueba de consola automatizada | Se detectó que `calcularModa` devolvía todos los elementos cuando ninguno se repetía | Corregir defecto de moda en rama `fix/` |
| 5 | Corrección de defecto en `fix/manejo-moda-sin-repeticion` con prueba de regresión, verificación de 0 comentarios, cierre de documentación XP y publicación en GitHub | Ninguno | Preparar Iteración 2 (importación CSV y correlación) |

---

# 15. Cambios solicitados durante la iteración

XP acepta que los requerimientos pueden cambiar. Registrar los cambios solicitados y la decisión del equipo.

| Fecha | Cambio solicitado | Historia afectada | Decisión |
|---|---|---|---|
| 07/12/2026 | Permitir calcular y mostrar varianza/desviación tanto poblacional como muestral, y entregar el código estrictamente sin comentarios | HU-03, HU-04 | Incorporar en la iteración actual |
| 08/12/2026 | Agregar regresión lineal y correlación entre dos series de datos | HU-05 | Posponer para la siguiente iteración |

### Decisiones posibles

- Incorporar en la iteración actual.
- Intercambiar por otra historia.
- Posponer para la siguiente iteración.
- Rechazar por no aportar valor suficiente.

---

# 16. Criterios de finalización de una historia

Una historia podrá considerarse terminada cuando:

☑ Cumple todos los criterios de aceptación.

☑ Las pruebas automatizadas son satisfactorias.

☑ Se realizó refactoring cuando fue necesario.

☑ El código cumple los estándares acordados.

☑ El código fue integrado en la rama correspondiente.

☑ No existen errores conocidos críticos.

☑ El cliente o responsable funcional acepta el resultado.

---

# 17. Resultado de la iteración

## Historias terminadas

| Historia | Estado | Resultado |
|---|---|---|
| HU-01 | Terminada | Gestión completa e interactiva del conjunto de datos con validación estricta y 8 pruebas exitosas |
| HU-02 | Terminada | Cálculo exacto de media, mediana, moda (incluyendo caso sin repeticiones), suma, mínimo y máximo |
| HU-03 | Terminada | Cálculo de rango, varianza y desviación estándar poblacional y muestral validados con pruebas TDD |
| HU-04 | Terminada | Menú interactivo de consola, cuartiles/IQR, tabla de frecuencias con gráfico ASCII y exportación `.txt` |

## Historias no terminadas

| Historia | Avance | Razón | Acción siguiente |
|---|---:|---|---|
| Ninguna (de las comprometidas) | 0 % | Todas las historias seleccionadas (HU-01 a HU-04) fueron completadas al 100% | Planear HU-05 para la Iteración 2 |

---

# 18. Retroalimentación del cliente

**Funcionalidades presentadas:**

Menú interactivo en consola con ingreso/edición de datos, carga de ejemplo, cálculo de tendencia central, cálculo de dispersión poblacional y muestral, resumen estadístico completo con cuartiles y tabla de frecuencias visual, y exportación de reportes a archivo `.txt`, todo con código Java limpio y libre de comentarios.

**Comentarios del cliente:**

La interacción por consola es clara, tolera errores de captura sin cerrarse y el reporte con gráfico de frecuencias facilita la interpretación inmediata de los datos. El estándar de código sin comentarios con nombres descriptivos resultó limpio y fácil de revisar.

**Cambios solicitados:**

Para la siguiente iteración se solicita incorporar importación de conjuntos desde archivos `.csv`, percentiles personalizados y análisis de correlación lineal entre dos variables.

---

# 19. Métricas de la iteración

| Métrica | Resultado |
|---|---:|
| Historias comprometidas | 4 |
| Historias terminadas | 4 |
| Puntos comprometidos | 14 |
| Puntos completados | 14 |
| Pruebas automatizadas | 26 |
| Pruebas exitosas | 26 |
| Defectos encontrados | 1 |
| Defectos corregidos | 1 |
| Commits realizados | 16 |
| Integraciones realizadas | 5 |

---

# 20. Retrospectiva

## ¿Qué funcionó bien?

1. El ciclo TDD (`RED → GREEN → REFACTOR`) permitió detectar de inmediato casos límite como datos insuficientes en varianza muestral y el comportamiento de la moda sin repeticiones.
2. El diseño simple separado por paquetes (`domain`, `exception`, `service`, `ui`) facilitó probar la consola interactiva de forma automatizada.
3. Las integraciones frecuentes mediante ramas `feature/` y `fix/` mantuvieron la rama `main` siempre compilable y en verde.

## ¿Qué problemas encontramos?

1. El caso borde de la moda cuando todos los valores tienen frecuencia 1 no se consideró inicialmente en HU-02 y requirió una rama de corrección posterior.
2. La redacción de métodos autoexplicativos sin comentarios exigió mayor cuidado al nombrar métodos y variables para preservar claridad.
3. La validación de entradas mixtas por consola (espacios múltiples, comas y punto y coma) requirió afinar expresiones regulares de separación.

## ¿Qué debemos mejorar en la siguiente iteración?

1. Incluir sistemáticamente pruebas de casos borde (0 elementos, 1 elemento, valores repetidos, valores negativos) desde la fase de diseño de criterios de aceptación.
2. Incorporar pruebas de carga con archivos CSV grandes antes de iniciar HU-05.
3. Automatizar una verificación de estilo y ausencia de comentarios dentro de los scripts de integración continua (`ci/verificar.ps1` y `ci/verificar.sh`).

## Acción de mejora prioritaria

Agregar una lista de verificación obligatoria de casos borde estadísticos (vacío, unitario, constante, negativo y sin repeticiones) antes de cada sesión RED de TDD.

**Responsable:** Valeria Castro

---

# 21. Planeación preliminar de la siguiente iteración

### Historias candidatas

| ID | Historia | Prioridad |
|---|---|---|
| HU-05 | Como usuario quiero importar datos desde archivos CSV y calcular correlación y regresión lineal entre dos variables | Alta |
| HU-06 | Como usuario quiero calcular percentiles arbitrarios y media ponderada para análisis académicos avanzados | Media |
| HU-07 | Como usuario quiero exportar el resumen estadístico en formato CSV y JSON además de texto plano | Baja |

### Deuda técnica pendiente

Considerar soporte de configuración regional (separador decimal con coma o punto) en el parseo de archivos CSV externos.

### Nuevas necesidades identificadas

Soporte para múltiples conjuntos de datos en memoria simultáneamente para habilitar comparaciones y análisis bivariados.

---

# Lista de verificación XP de la iteración

Antes de finalizar, verificar cuáles prácticas de XP fueron utilizadas:

☑ Planning Game / planeación mediante historias

☑ User Stories

☑ Small Releases

☑ Pair Programming

☑ Test-Driven Development

☑ Refactoring

☑ Simple Design

☑ Continuous Integration

☑ Collective Code Ownership

☑ Coding Standards

☑ Retroalimentación frecuente del cliente

### Reflexión final

**¿De qué manera las prácticas de XP ayudaron al equipo a responder a cambios y mantener la calidad del software durante esta iteración?**

El uso combinado de historias pequeñas, diseño simple y TDD permitió incorporar sin fricción la solicitud del cliente de soportar cálculo poblacional y muestral simultáneo, así como corregir de forma segura el defecto de moda sin repeticiones gracias a la red de 26 pruebas automatizadas. Además, las integraciones frecuentes y el refactoring continuo mantuvieron el código limpio, modular, sin comentarios innecesarios y listo para entregarse en todo momento.
