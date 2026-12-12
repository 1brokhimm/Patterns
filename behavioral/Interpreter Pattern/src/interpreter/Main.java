package interpreter;

public class Main {

    public static void main(String[] args) {

        Expression spamChecker = new NotExpression("spam");

        String[] messages = {
                "Hello everyone",
                "This is spam",
                "Welcome to Java",
                "Spam message"
        };

        for (String message : messages) {
            System.out.println(
                    message + " -> " + spamChecker.interpret(message)
            );
        }
    }
}