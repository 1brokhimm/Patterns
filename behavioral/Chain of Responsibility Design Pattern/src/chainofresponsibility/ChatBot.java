package chainofresponsibility;

public class ChatBot extends SupportHandler {

    @Override
    protected boolean canHandle(Ticket t) {
        return t.getLevel() == 1;
    }

    @Override
    protected void process(Ticket t) {
        System.out.println(
                "[Bot] Tiket #" + t.getId()
                        + " hal qilindi: " + t.getMessage()
        );
    }
}