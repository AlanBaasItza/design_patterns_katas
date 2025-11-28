# Template Method – Challenge

## Objetivo del reto

Refactorizar el código existente para:

- Evitar duplicar la **secuencia de pasos** de un proceso.
- Hacer explícito el **flujo general** de generación de un reporte.
- Permitir que las variantes del proceso cambien solo en los detalles específicos.

Usa el patrón **Template Method** para estructurar el algoritmo de procesamiento de datos.

---

## Contexto

Estás creando un sistema para generar **reportes de ventas**.  
Por ahora solo tienes una implementación sencilla que genera un reporte a partir de datos CSV.

El proceso actual (en `CsvReportGenerator`) es:

1. Cargar datos desde un archivo CSV.
2. Procesar los datos (simulado).
3. Generar un reporte en texto.
4. Mostrar el reporte en consola.

En el futuro, necesitarás:

- Generar reportes a partir de una **API externa**.
- Generar reportes a partir de **otra fuente de datos** (por ejemplo, base de datos).

Si sigues copiando y pegando el mismo flujo de pasos, terminarás con mucho código duplicado y difícil de mantener.

---

## Código a modificar

Revisa también los archivos `.java` en esta carpeta.

```java
// CsvReportGenerator.java (versión simplificada)
public class CsvReportGenerator {

    public void generateReport(String filePath) {
        System.out.println("== Iniciando generación de reporte CSV ==");

        // 1. Cargar datos
        System.out.println("Cargando datos desde archivo CSV: " + filePath);
        // Simulación de carga
        String rawData = "datos,simulados,desde,csv";

        // 2. Procesar datos
        System.out.println("Procesando datos CSV...");
        String processedData = rawData.toUpperCase(); // solo un ejemplo simple

        // 3. Generar reporte
        System.out.println("Generando reporte de ventas (formato texto)...");
        String report = "REPORTE CSV: " + processedData;

        // 4. Mostrar reporte
        System.out.println("Mostrando reporte:");
        System.out.println(report);

        System.out.println("== Fin de generación de reporte CSV ==\n");
    }
}
```

```java
// Main.java
public class Main {
    public static void main(String[] args) {
        CsvReportGenerator generator = new CsvReportGenerator();
        generator.generateReport("ventas.csv");
    }
}
```

---

## Instrucciones de refactorización

1. **Identifica los pasos generales del proceso:**
   - Cargar datos (puede variar según la fuente).
   - Procesar datos (puede variar).
   - Generar reporte (puede variar).
   - Mostrar o guardar reporte (podría ser común o variable).

2. **Crea una clase base abstracta `DataProcessor`:**
   - Define un método plantilla (template method), por ejemplo:
     ```java
     public final void generateReport() {
         loadData();
         processData();
         String report = createReport();
         showReport(report);
     }
     ```
   - Declara métodos abstractos para los pasos que deben variar:
     ```java
     protected abstract void loadData();
     protected abstract void processData();
     protected abstract String createReport();
     ```
   - Implementa métodos concretos para pasos comunes (si aplica), por ejemplo:
     ```java
     protected void showReport(String report) {
         System.out.println("Mostrando reporte:");
         System.out.println(report);
     }
     ```

3. **Crea la clase concreta `CsvDataProcessor`:**
   - Extiende `DataProcessor`.
   - Implementa los métodos abstractos:
     - `loadData()` debe simular la carga desde CSV.
     - `processData()` debe simular el procesamiento.
     - `createReport()` debe crear el texto de reporte a partir de los datos procesados.

4. **Opcional (para mostrar la ventaja):**  
   Crea otra subclase `ApiDataProcessor` que:
   - Simule la carga desde una API (en vez de un archivo).
   - Procese datos de otra forma.
   - Genere un reporte similar.

5. **Refactoriza `Main`:**
   - En lugar de usar `CsvReportGenerator` con todo en un solo método, usa:
     ```java
     DataProcessor csvProcessor = new CsvDataProcessor("ventas.csv");
     csvProcessor.generateReport();
     ```

---

## Preguntas de reflexión

- ¿Qué parte del algoritmo está fija y qué parte es variable?
- ¿Qué tan fácil sería ahora agregar un `DatabaseDataProcessor`?
- ¿Cómo asegura el método plantilla que el orden de los pasos **no se rompa** en las subclases?

---

## Tips de implementación

- Marca el método plantilla como `final` para evitar que las subclases cambien el flujo general.
- Usa atributos protegidos (`protected`) en la clase base para compartir datos comunes (por ejemplo, `rawData`, `processedData`).
- Mantén los pasos lo suficientemente generales para que varias subclases los puedan aprovechar.

---

Cuando termines, compara tu solución con la propuesta en [`../solution`](../solution).