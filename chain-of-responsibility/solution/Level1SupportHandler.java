public class Level1SupportHandler extends SupportHandler {

    @Override
    protected boolean canHandle(SupportRequest request) {
        return request.getLevel() == 1;
    }

    @Override
    protected void process(SupportRequest request) {
        System.out.println("L1: Atendiendo solicitud básica: " + request.getDescription());
    }
}