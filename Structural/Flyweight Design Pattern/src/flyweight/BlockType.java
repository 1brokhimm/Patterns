package flyweight;

public class BlockType {

    private String name;
    private String texture;
    private String color;

    public BlockType(String name, String texture, String color) {
        this.name = name;
        this.texture = texture;
        this.color = color;
    }

    public String getName() {
        return name;
    }

    public String getTexture() {
        return texture;
    }

    public String getColor() {
        return color;
    }
}