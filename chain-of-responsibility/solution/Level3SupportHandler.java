public class Level3SupportHandler extends SupportHandler {

    @Override
    protected boolean canHandle(SupportRequest request) {
        return request.getLevel() == 3;
    }

    @Override
    protected void process(SupportRequest request) {
        System.out.println("L3: Atendiendo solicitud compleja/crítica: " + request.getDescription());
    }
}