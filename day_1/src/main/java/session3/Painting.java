package session3;

public class Painting extends Item{
    private int height;
    private int width;
    private boolean isWater;
    private boolean isFramed;

    public Painting() {
    }

    public Painting(String id, int value, String creator, int height, int width, boolean isWater, boolean isFramed) {
        super(id, value, creator);
        this.height = height;
        this.width = width;
        this.isWater = isWater;
        this.isFramed = isFramed;
    }

    public int getHeight() {
        return height;
    }

    public void setHeight(int height) {
        this.height = height;
    }

    public int getWidth() {
        return width;
    }

    public void setWidth(int width) {
        this.width = width;
    }

    public boolean isWater() {
        return isWater;
    }

    public void setWater(boolean water) {
        isWater = water;
    }

    public boolean isFramed() {
        return isFramed;
    }

    public void setFramed(boolean framed) {
        isFramed = framed;
    }

    @Override
    public void input() {
        super.input();
        setHeight(InputHelper.inputInt("Enter item height: "));
        setWidth(InputHelper.inputInt("Enter item width: "));
        setWater(InputHelper.inputBoolean("Item is water? "));
        setFramed(InputHelper.inputBoolean("Item is framed? "));
    }

    @Override
    public String toString() {
        return super.toString() + String
                .format(getCellSpace() + "|" + getCellSpace() + "|" + getCellSpace() + "|" + getCellSpace() + "|",
                        height, width, isWater, isFramed);
    }
}
