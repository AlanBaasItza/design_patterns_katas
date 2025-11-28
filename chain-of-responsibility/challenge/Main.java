public class Main {
    public static void main(String[] args) {
        SupportRequestHandler handler = new SupportRequestHandler();

        handler.handle("No puedo iniciar sesión", 1);
        handler.handle("La aplicación se cierra inesperadamente", 2);
        handler.handle("Pérdida de datos en producción", 3);
        handler.handle("Petición fuera de alcance", 4);
    }
}