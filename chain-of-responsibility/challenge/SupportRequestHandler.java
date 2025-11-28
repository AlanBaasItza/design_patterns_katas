public class SupportRequestHandler {

    public void handle(String description, int level) {
        if (level == 1) {
            System.out.println("L1: Atendiendo solicitud básica: " + description);
        } else if (level == 2) {
            System.out.println("L2: Atendiendo solicitud intermedia: " + description);
        } else if (level == 3) {
            System.out.println("L3: Atendiendo solicitud compleja/critica: " + description);
        } else {
            System.out.println("Nivel de soporte no soportado para la solicitud: " + description);
        }
    }
}