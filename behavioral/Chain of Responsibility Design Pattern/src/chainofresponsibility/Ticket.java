package chainofresponsibility;

public class Ticket {

    private int id;
    private String message;
    private int level;

    public Ticket(int id, String message, int level) {
        this.id = id;
        this.message = message;
        this.level = level;
    }

    public int getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public int getLevel() {
        return level;
    }
}