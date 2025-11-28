public abstract class SupportHandler {

    private SupportHandler next;

    public void setNext(SupportHandler next) {
        this.next = next;
    }

    public void handle(SupportRequest request) {
        if (canHandle(request)) {
            process(request);
        } else if (next != null) {
            next.handle(request);
        } else {
            System.out.println("Nivel de soporte no soportado para la solicitud: "
                    + request.getDescription());
        }
    }

    protected abstract boolean canHandle(SupportRequest request);

    protected abstract void process(SupportRequest request);
}