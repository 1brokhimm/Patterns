package flyweight;

import java.util.ArrayList;
import java.util.List;

public class World {

    private List<Block> blocks = new ArrayList<>();

    public void addBlock(int x, int y, int z, String type) {

        BlockType blockType =
                BlockFactory.getBlockType(type);

        Block block = new Block(x, y, z, blockType);

        blocks.add(block);
    }

    public void render() {

        System.out.println("\n===== MINECRAFT WORLD =====");

        for (Block block : blocks) {
            block.render();
        }

        System.out.println("---------------------------");

        System.out.println(
                "Total blocks: " + blocks.size()
        );

        System.out.println(
                "Unique BlockType objects: "
                        + BlockFactory.getTotalBlockTypes()
        );
    }
}