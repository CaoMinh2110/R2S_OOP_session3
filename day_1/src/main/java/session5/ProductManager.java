package session5;

import java.lang.reflect.Field;
import java.util.Optional;
import java.util.Scanner;

public class ProductManager {
    private final int MAX = 10;
    private final Product[] products = new Product[MAX];
    private int productCount;
    private static final Scanner sc = new Scanner(System.in);

    public void addProduct(Product product) throws IllegalArgumentException {
        if(productCount == MAX) throw new IllegalArgumentException(ErrorMessage.PRODUCT_LIMIT_EXCEEDED.getMessage());

        for (int i = 0; i < productCount; i++) {
            if (products[i].getProductID() == product.getProductID())
                throw new IllegalArgumentException(ErrorMessage.ID_DUPLICATED.getMessage());
        }

        if (product.getPrice() < 0 ||product.getQuantity() < 0)
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUM.getMessage());

        products[productCount] = product;

        productCount++;
    }

    public Product getProductByID (int id) throws ProductNotFoundException {
        for (int i = 0; i < productCount; i++) {
            if (products[i].getProductID() == id)
                return products[i];
        }

        throw new ProductNotFoundException(ErrorMessage.PRODUCT_NOT_FOUND.getMessage());
    }

    public void updateProductQuantity (int id, int quantity) throws ProductNotFoundException {
        for (int i = 0; i < productCount; i++) {
            if (products[i].getProductID() == id) {
                if (quantity < 0)
                    throw new IllegalArgumentException(ErrorMessage.INVALID_NUM.getMessage());
                else
                    products[i].setQuantity(quantity);
                return;
            }
        }

        throw new ProductNotFoundException(ErrorMessage.PRODUCT_NOT_FOUND.getMessage());
    }

    private Product setProduct (){
        try {
            System.out.print("\nEnter product ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter product name: ");
            String name = sc.nextLine();

            System.out.print("Enter product price: ");
            float price = Float.parseFloat(sc.nextLine());

            System.out.print("Enter product quantity: ");
            int quantity = Integer.parseInt(sc.nextLine());

            return new Product(id, name, price, quantity);
        } catch (IllegalArgumentException e){
            throw new IllegalArgumentException(ErrorMessage.INVALID_NUM.getMessage());
        }
    }

    private void displayHeader () {
        Field[] fields = Product.class.getDeclaredFields();

        for (Field field : fields)
            System.out.printf("|%-20s", field.getName());

        System.out.println("|");
    }

    private void displayBorder () {
        Field[] fields = Product.class.getDeclaredFields();
        StringBuilder border = new StringBuilder();

        for (Field _ : fields)
            border.append(String.format("+%-20s", "").replace(' ', '-'));

        System.out.println(border.append("+"));
    }

    public static void main(String[] args) {
        ProductManager pm = new ProductManager();
        int id, quantity;
        while (true) {
            try {
                System.out.println("\n1. Add a product to the array.");
                System.out.println("2. Retrive a product by its ID.");
                System.out.println("3. Update the quantity of a product.");
                System.out.println("4. Quit.");
                System.out.print("\nEnter your choice: ");
                String choice = sc.nextLine();

                switch (choice) {
                    case "1" -> pm.addProduct(pm.setProduct());
                    case "2" -> {
                        System.out.print("\nEnter product ID: ");
                        id = Integer.parseInt(sc.nextLine());

                        Product product = pm.getProductByID(id);

                        Optional<Product> optProduct = Optional.ofNullable(product);

                        if (optProduct.isPresent()) {
                            pm.displayBorder();
                            pm.displayHeader();
                            pm.displayBorder();
                            product.displayProductInfo();
                            pm.displayBorder();
                        }
                    }
                    case "3" -> {
                        System.out.print("\nEnter product ID: ");
                        id = Integer.parseInt(sc.nextLine());

                        System.out.print("\nEnter new quantity: ");
                        quantity = Integer.parseInt(sc.nextLine());

                        pm.updateProductQuantity(id, quantity);
                    }
                    case "4" -> {
                        return;
                    }
                }
            } catch (ProductNotFoundException | IllegalArgumentException pe) {
                System.out.println(pe.getMessage());
            }
        }
    }
}
