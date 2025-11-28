public class Level2SupportHandler extends SupportHandler {

    @Override
    protected boolean canHandle(SupportRequest request) {
        return request.getLevel() == 2;
    }

    @Override
    protected void process(SupportRequest request) {
        System.out.println("L2: Atendiendo solicitud intermedia: " + request.getDescription());
    }
}