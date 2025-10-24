package session4;

public class Electronics extends Product{
    private final String brand;

    public Electronics(int id, String name, float price, String brand) {
        super(id, name, price);
        this.brand = brand;
    }

    @Override
    public void display() {
        System.out.println(super.toString() + String.format("|%-20s|%-20s|", getClass().getSimpleName(), brand));
    }
}
