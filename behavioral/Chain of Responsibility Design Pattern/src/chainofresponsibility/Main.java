package chainofresponsibility;

public class Main {

    public static void main(String[] args) {

        SupportHandler chatBot = new ChatBot();
        SupportHandler operator = new Operator();
        SupportHandler manager = new Manager();

        chatBot.setNext(operator);
        operator.setNext(manager);


        Ticket ticket1 = new Ticket(
                1,
                "Parolni qanday o'zgartiraman?",
                1
        );

        Ticket ticket2 = new Ticket(
                2,
                "To'lov o'tmadi",
                2
        );

        Ticket ticket3 = new Ticket(
                3,
                "Pulni qaytarish",
                3
        );

        Ticket ticket4 = new Ticket(
                4,
                "Ma'lumotlar sizib chiqdi",
                4
        );

        
        chatBot.handle(ticket1);
        chatBot.handle(ticket2);
        chatBot.handle(ticket3);
        chatBot.handle(ticket4);
    }
}