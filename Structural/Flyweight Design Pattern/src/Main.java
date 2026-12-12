import flyweight.*;

public class Main {

    public static void main(String[] args) {

        World world = new World();

        world.addBlock(0, 0, 0, "Grass");
        world.addBlock(1, 0, 0, "Grass");
        world.addBlock(2, 0, 0, "Stone");
        world.addBlock(3, 0, 0, "Grass");
        world.addBlock(4, 0, 0, "Dirt");

        world.render();

        System.out.println("\n===== FLYWEIGHT TEST =====");

        BlockType grass1 = BlockFactory.getBlockType("Grass");
        BlockType grass2 = BlockFactory.getBlockType("Grass");
        BlockType stone = BlockFactory.getBlockType("Stone");

        System.out.println("Grass1 == Grass2: " + (grass1 == grass2));
        System.out.println("Grass1 == Stone: " + (grass1 == stone));
    }
}