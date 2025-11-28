# Template Method – Solution

> ⚠️ **Importante**  
> Si aún no has intentado resolver el reto por tu cuenta, te recomiendo regresar a la carpeta [`challenge`](../challenge) y hacerlo antes de seguir leyendo esta solución.

---

## Principales cambios realizados

1. Se creó la clase abstracta `DataProcessor` que define el **método plantilla** `generateReport()`.
2. Se extrajeron los pasos del algoritmo en métodos protegidos:
   - `loadData()`
   - `processData()`
   - `createReport()`
   - `showReport(String report)` (implementación común).
3. Se implementó `CsvDataProcessor` como una subclase concreta:
   - Implementa la carga, procesamiento y generación de reporte para CSV.
4. Se agregó `ApiDataProcessor` como otro ejemplo de subclase:
   - Simula cargar datos desde una API y procesarlos de otra manera.
5. `Main` ahora:
   - Trabaja con la abstracción `DataProcessor`.
   - Puede usar fácilmente distintas implementaciones (`CsvDataProcessor`, `ApiDataProcessor`) con el mismo flujo.

---

## Nueva estructura de clases

```text
DataProcessor          (abstract class, Template)
   ↑
   ├── CsvDataProcessor   (Concrete class)
   └── ApiDataProcessor   (Concrete class)

Main                  (Cliente)
```

---

## Ejemplo de uso del Template Method

En la solución, el `Main` puede crear y usar diferentes procesadores:

```java
public class Main {
    public static void main(String[] args) {
        DataProcessor csvProcessor = new CsvDataProcessor("ventas.csv");
        csvProcessor.generateReport();

        DataProcessor apiProcessor = new ApiDataProcessor("https://api.example.com/sales");
        apiProcessor.generateReport();
    }
}
```

El método `generateReport()` es el mismo para ambos; lo que cambia es la implementación de los pasos específicos.

---

## Salida esperada del programa

Un ejemplo de salida:

```text
== Iniciando generación de reporte ==
Cargando datos desde archivo CSV: ventas.csv
Procesando datos CSV...
Generando reporte de ventas (formato texto)...
Mostrando reporte:
REPORTE CSV: DATOS,SIMULADOS,DESDE,CSV
== Fin de generación de reporte ==

== Iniciando generación de reporte ==
Llamando a API externa: https://api.example.com/sales
Procesando datos de API...
Generando reporte de ventas desde API...
Mostrando reporte:
REPORTE API: DATOS DESDE API
== Fin de generación de reporte ==
```

*(Los textos concretos pueden variar, pero el flujo general debe ser el mismo.)*

---

## Cómo extender la funcionalidad

Para agregar un nuevo tipo de procesador, por ejemplo `DatabaseDataProcessor`:

1. **Crear una nueva subclase:**

   ```java
   public class DatabaseDataProcessor extends DataProcessor {

       private String connectionString;

       public DatabaseDataProcessor(String connectionString) {
           this.connectionString = connectionString;
       }

       @Override
       protected void loadData() {
           System.out.println("Conectando a la base de datos: " + connectionString);
           rawData = "datos simulados desde bd";
       }

       @Override
       protected void processData() {
           System.out.println("Procesando datos de base de datos...");
           processedData = rawData.toLowerCase();
       }

       @Override
       protected String createReport() {
           System.out.println("Generando reporte de ventas desde BD...");
           return "REPORTE BD: " + processedData;
       }
   }
   ```

2. **Usarla en el cliente:**

   ```java
   DataProcessor dbProcessor = new DatabaseDataProcessor("jdbc://servidor/bd");
   dbProcessor.generateReport();
   ```

No necesitas cambiar:

- `DataProcessor`
- `CsvDataProcessor`
- `ApiDataProcessor`

Esto muestra claramente el principio **Open/Closed**.

---

## Lecciones clave

- Template Method te ayuda a:
  - Fijar un **flujo común**.
  - Permitir variaciones controladas en pasos específicos.
- Reduce duplicación y facilita la extensión por medio de herencia.
- Funciona muy bien cuando:
  - El algoritmo general es estable.
  - Las variaciones son relativamente pequeñas y encajan como pasos claramente definidos.