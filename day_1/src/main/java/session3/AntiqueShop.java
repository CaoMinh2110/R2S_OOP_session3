package session3;

import java.util.Scanner;

public class AntiqueShop {
    private final Scanner scanner = new Scanner(System.in);

    private String menu1 (){
        String choice;

        System.out.println("\n=============================");
        System.out.println("1. Add new Item");
        System.out.println("2. Display all Item");
        System.out.println("3. Display Item by type");
        System.out.println("4. Find Item by creator");
        System.out.println("5. Quit");

        System.out.print("\nEnter your choice: ");
        choice = scanner.nextLine().trim();

        return choice;
    }

    private String menu2 (){
        String choice;

        System.out.println("\n=============================");
        System.out.println("1. Vase");
        System.out.println("2. Statue");
        System.out.println("3. Painting");

        System.out.print("\nChoose item type: ");
        choice = scanner.nextLine().trim();

        return choice;
    }

    public static void main(String[] args) {
        AntiqueShop as = new AntiqueShop();
        ItemList list = new ItemList();

        while (true) {
            switch (as.menu1()) {
                case "1" -> {
                    Item newItem = null;

                    while (newItem == null) {
                        switch (as.menu2()){
                            case "1" -> newItem = new Vase();
                            case "2" -> newItem = new Statue();
                            case "3" -> newItem = new Painting();
                            default -> System.out.println("\nInvalid choice. Please try again!");
                        }
                    }

                    if (list.addItem(newItem))
                        System.out.println("\nYour item had been added");
                    else System.out.println("\nError: can't added this item");
                }
                case "2" -> list.displayAll();
                case "3" -> {
                    String value = "";

                    while (value.isEmpty()) {
                        switch (as.menu2()){
                            case "1" -> value = Vase.class.getName();
                            case "2" -> value = Statue.class.getName();
                            case "3" -> value = Painting.class.getName();
                            default -> System.out.println("\nError: Invalid choice. Please try again!");
                        }
                    }
                    list.displayItemByType(value);
                }
                case "4" -> {
                    System.out.print("\nEnter creator: ");
                    String creator = as.scanner.nextLine().trim();
                    list.findItem(creator);
                }
                case "5" -> {
                    return;
                }
                default -> System.out.println("\nError: Invalid choice. Please try again!");
            }
        }
    }
}
