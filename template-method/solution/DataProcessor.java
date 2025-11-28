public abstract class DataProcessor {

    protected String rawData;
    protected String processedData;

    // Método plantilla: define el flujo general del algoritmo
    public final void generateReport() {
        System.out.println("== Iniciando generación de reporte ==");
        loadData();
        processData();
        String report = createReport();
        showReport(report);
        System.out.println("== Fin de generación de reporte ==\n");
    }

    // Pasos variables que las subclases deben implementar
    protected abstract void loadData();

    protected abstract void processData();

    protected abstract String createReport();

    // Paso común (puede sobrescribirse si se desea, pero aquí es concreto)
    protected void showReport(String report) {
        System.out.println("Mostrando reporte:");
        System.out.println(report);
    }
}