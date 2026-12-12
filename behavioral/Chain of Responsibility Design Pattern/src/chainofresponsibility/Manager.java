package chainofresponsibility;

public class Manager extends SupportHandler {

    @Override
    protected boolean canHandle(Ticket t) {
        return t.getLevel() == 3;
    }

    @Override
    protected void process(Ticket t) {
        System.out.println(
                "[Menejer] Tiket #" + t.getId()
                        + " hal qilindi: " + t.getMessage()
        );
    }
}