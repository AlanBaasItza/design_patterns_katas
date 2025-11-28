public class Main {
    public static void main(String[] args) {
        SupportHandler l1 = new Level1SupportHandler();
        SupportHandler l2 = new Level2SupportHandler();
        SupportHandler l3 = new Level3SupportHandler();

        l1.setNext(l2);
        l2.setNext(l3);

        SupportRequest request1 = new SupportRequest("No puedo iniciar sesión", 1);
        SupportRequest request2 = new SupportRequest("La aplicación se cierra inesperadamente", 2);
        SupportRequest request3 = new SupportRequest("Pérdida de datos en producción", 3);
        SupportRequest request4 = new SupportRequest("Petición fuera de alcance", 4);

        l1.handle(request1);
        l1.handle(request2);
        l1.handle(request3);
        l1.handle(request4);
    }
}