package chainofresponsibility;

public class Operator extends SupportHandler {

    @Override
    protected boolean canHandle(Ticket t) {
        return t.getLevel() == 2;
    }

    @Override
    protected void process(Ticket t) {
        System.out.println(
                "[Operator] Tiket #" + t.getId()
                        + " hal qilindi: " + t.getMessage()
        );
    }
}