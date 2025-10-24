package session3;

public class Statue extends Item{
    private int weight;
    private String color;

    public Statue() {
    }

    public Statue(String id, int value, String creator, int weight, String color) {
        super(id, value, creator);
        this.weight = weight;
        this.color = color;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    @Override
    public void input() {
        super.input();
        setWeight(InputHelper.inputInt("Enter item weight: "));
        setColor(InputHelper.inputString("Enter item color: "));
    }

    @Override
    public String toString() {
        return super.toString() + String
                .format(getCellSpace() + "|" + getCellSpace() + "|", weight, color);
    }
}
