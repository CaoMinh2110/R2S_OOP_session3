package session4;

import java.lang.reflect.Field;

public class Program {
    private final Product[] products = new Product[MAX];
    private byte numOfProduct;

    private static final byte MAX = 100;
    private static final StringBuilder SYSTEM_MENU = new StringBuilder();
    private static final StringBuilder PRODUCT_TYPE_MENU = new StringBuilder();

    public Program() {
        SYSTEM_MENU.append("\n================ MENU ================");
        SYSTEM_MENU.append("\n1. Add product");
        SYSTEM_MENU.append("\n2. Display all product");
        SYSTEM_MENU.append("\n3. Find product by ID");
        SYSTEM_MENU.append("\n4. Quit");

        PRODUCT_TYPE_MENU.append("\n============ PRODUCT TYPE ============");
        PRODUCT_TYPE_MENU.append("\n1. Electronics");
        PRODUCT_TYPE_MENU.append("\n2. Clothing");
    }

    private String getMenuChoice(StringBuilder menu) {
        System.out.println(menu);

        return InputHelper.inputString("\nEnter your choice: ");
    }

    public void addProduct() {
        Product product = null;

        int id = InputHelper.inputInt("\nEnter product ID: ");
        String name = InputHelper.inputString("Enter product name: ");
        float price = InputHelper.inputFLoat("Enter product price: ");

        while (product == null) {
            switch (getMenuChoice(PRODUCT_TYPE_MENU)) {
                case "1" -> {
                    String brand = InputHelper.inputString("\nEnter product brand: ");
                    product = new Electronics(id, name, price, brand);
                }
                case "2" -> {
                    int size = InputHelper.inputInt("\nEnter product size: ");
                    product = new Clothing(id, name, price, size);
                }
                default -> throw new IllegalStateException("\nUnexpected value! Try again");
            }
        }

        products[numOfProduct] = product;
        numOfProduct++;
    }

    public void displayProduct() {
        displayHeader();

        for (int i = 0; i < numOfProduct; i++) {
            products[i].display();
            displayBorder();
        }
    }

    public Product findProduct(int id) {
        for (int i = 0; i < numOfProduct; i++) {
            if (products[i].getId() == id) {
                return products[i];
            }
        }

        System.out.println("\nProduct not found!");
        return null;
    }

    public static void main(String[] args) {
        Program p = new Program();

        while (true) {
            switch (p.getMenuChoice(SYSTEM_MENU)) {
                case "1" -> p.addProduct();
                case "2" -> p.displayProduct();
                case "3" -> {
                    int id = InputHelper.inputInt("\nEnter product ID: ");
                    p.displayHeader();
                    p.findProduct(id).display();
                    p.displayBorder();
                }
                case "4" -> {
                    return;
                }
                default -> throw new IllegalStateException("\nUnexpected value! Try again");
            }
        }
    }

    private void displayHeader() {
        StringBuilder header = new StringBuilder();

        displayBorder();

        for (Field field : Product.class.getDeclaredFields()) {
            header.append(String.format("|%-20s", field.getName()));
        }

        header.append(String.format("|%-20s|%-20s|", "Type", "Brand/Size"));

        System.out.println(header);

        displayBorder();
    }

    private void displayBorder() {
        System.out.println("+" + String
                .format("%-20s+", "")
                .replace(' ', '-')
                .repeat(5)
        );
    }
}
