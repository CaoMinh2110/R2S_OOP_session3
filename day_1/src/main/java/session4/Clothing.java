package session4;

public class Clothing extends Product {
    private final int size;

    public Clothing(int id, String name, float price, int size) {
        super(id, name, price);
        this.size = size;
    }

    @Override
    public void display() {
        System.out.println(super.toString() + String.format("|%-20s|%-20s|", getClass().getSimpleName(), size));
    }
}
