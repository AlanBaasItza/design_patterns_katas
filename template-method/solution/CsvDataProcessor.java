public class CsvDataProcessor extends DataProcessor {

    private String filePath;

    public CsvDataProcessor(String filePath) {
        this.filePath = filePath;
    }

    @Override
    protected void loadData() {
        System.out.println("Cargando datos desde archivo CSV: " + filePath);
        // Simulación de carga
        rawData = "datos,simulados,desde,csv";
    }

    @Override
    protected void processData() {
        System.out.println("Procesando datos CSV...");
        // Ejemplo simple: convertir a mayúsculas
        processedData = rawData.toUpperCase();
    }

    @Override
    protected String createReport() {
        System.out.println("Generando reporte de ventas (formato texto)...");
        return "REPORTE CSV: " + processedData;
    }
}