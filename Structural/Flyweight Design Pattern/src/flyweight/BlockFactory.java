package flyweight;

import java.util.HashMap;
import java.util.Map;

public class BlockFactory {

    private static final Map<String, BlockType> blockTypes =
            new HashMap<>();

    public static BlockType getBlockType(String name) {

        if (!blockTypes.containsKey(name)) {

            BlockType blockType = createBlockType(name);

            blockTypes.put(name, blockType);

            System.out.println(
                    "New BlockType created: " + name
            );
        }

        return blockTypes.get(name);
    }

    private static BlockType createBlockType(String name) {

        switch (name) {

            case "Grass":
                return new BlockType(
                        "Grass", "grass.png", "Green"
                );

            case "Stone":
                return new BlockType(
                        "Stone", "stone.png", "Gray"
                );

            case "Dirt":
                return new BlockType(
                        "Dirt", "dirt.png", "Brown"
                );

            case "Water":
                return new BlockType(
                        "Water", "water.png", "Blue"
                );

            default:
                throw new IllegalArgumentException(
                        "Unknown block type: " + name
                );
        }
    }

    public static int getTotalBlockTypes() {
        return blockTypes.size();
    }
}