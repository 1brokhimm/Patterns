public class Main {

    public static void main(String[] args) {

        Game game1 = new RacingGame(new JavaDeveloper());
        Game game2 = new RacingGame(new CppDeveloper());

        Game game3 = new FootballGame(new JavaDeveloper());
        Game game4 = new FootballGame(new CppDeveloper());

        game1.developGame();
        game2.developGame();
        game3.developGame();
        game4.developGame();
    }
}