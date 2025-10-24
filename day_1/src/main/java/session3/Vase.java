package session3;

public class Vase extends Item{
    private int height;
    private String material;

    public Vase() {
    }

    public Vase(String id, int value, String creator, int height, String material) {
        super(id, value, creator);
        this.height = height;
        this.material = material;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public String getMaterial() {
        return material;
    }

    public void setMaterial(String material) {
        this.material = material;
    }

    @Override
    public void input() {
        super.input();
        setHeight(InputHelper.inputInt("Enter item height: "));
        setMaterial(InputHelper.inputString("Enter item material: "));
    }

    @Override
    public String toString() {
        return super.toString() + String
                .format(getCellSpace() + "|" + getCellSpace() + "|", height, material);
    }
}
