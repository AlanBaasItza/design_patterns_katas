public class ApiDataProcessor extends DataProcessor {

    private String apiEndpoint;

    public ApiDataProcessor(String apiEndpoint) {
        this.apiEndpoint = apiEndpoint;
    }

    @Override
    protected void loadData() {
        System.out.println("Llamando a API externa: " + apiEndpoint);
        // Simulación de llamada a API
        rawData = "datos simulados desde api";
    }

    @Override
    protected void processData() {
        System.out.println("Procesando datos de API...");
        // Ejemplo simple: reemplazar espacios por guiones
        processedData = rawData.replace(" ", "-").toUpperCase();
    }

    @Override
    protected String createReport() {
        System.out.println("Generando reporte de ventas desde API...");
        return "REPORTE API: " + processedData;
    }
}