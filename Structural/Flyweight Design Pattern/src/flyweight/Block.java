package flyweight;

public class Block {

    private int x;
    private int y;
    private int z;

    private BlockType blockType;

    public Block(int x, int y, int z, BlockType blockType) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.blockType = blockType;
    }

    public BlockType getBlockType() {
        return blockType;
    }

    public void render() {
        System.out.println(
                blockType.getName()
                        + " | Position: ("
                        + x + ", " + y + ", " + z + ")"
                        + " | Texture: " + blockType.getTexture()
                        + " | Color: " + blockType.getColor()
        );
    }
}