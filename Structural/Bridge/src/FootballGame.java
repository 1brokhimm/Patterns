public class FootballGame extends Game{
    public FootballGame(Developer developer) {
        super(developer);
    }
    @Override
    public void developGame() {
        System.out.println("Football Game yaratish");
        developer.WriteCode();
    }
}
