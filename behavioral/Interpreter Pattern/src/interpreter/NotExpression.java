package interpreter;

public class NotExpression implements Expression {

    private String word;

    public NotExpression(String word) {
        this.word = word;
    }

    @Override
    public boolean interpret(String context) {
        return !context.toLowerCase().contains(word.toLowerCase());
    }
}