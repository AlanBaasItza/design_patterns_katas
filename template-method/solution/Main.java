public class Main {
    public static void main(String[] args) {
        DataProcessor csvProcessor = new CsvDataProcessor("ventas.csv");
        csvProcessor.generateReport();

        DataProcessor apiProcessor = new ApiDataProcessor("https://api.example.com/sales");
        apiProcessor.generateReport();
    }
}