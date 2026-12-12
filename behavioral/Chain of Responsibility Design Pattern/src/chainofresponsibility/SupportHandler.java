package chainofresponsibility;

public abstract class SupportHandler {

    protected SupportHandler next;

    public void setNext(SupportHandler next) {
        this.next = next;
    }

    public void handle(Ticket t) {

        if (canHandle(t)) {

            process(t);

        } else if (next != null) {

            next.handle(t);

        } else {

            System.out.println(
                    "Tiket #" + t.getId() + " hal qilinmadi!"
            );
        }
    }

    protected abstract boolean canHandle(Ticket t);

    protected abstract void process(Ticket t);
}