package session3;

import java.lang.reflect.Field;
import java.util.HashSet;
import java.util.Set;

public class ItemList {
    private final int MAX = 100;
    private final Item[] list = new Item[MAX];
    private int numOfItem;

    public ItemList() {
//        debug
        list[0] = new Vase("v001", 10, "Minh", 100, "Gỗ");
        list[1] = new Statue("s001", 11, "Long", 10, "Yellow");
        list[2] = new Painting("p001", 12, "Linh", 50, 50, true, false);
        list[3] = new Vase("v002", 20, "Long", 200, "Thép");
        list[4] = new Statue("s002", 21, "Linh", 15, "Green");
        list[5] = new Painting("p002", 22, "Minh", 20, 40, false, true);
        numOfItem = 6;
    }

    public boolean addItem(Item item) {
        if (numOfItem == MAX) {
            System.out.println("\nMax item allowed!");
            return false;
        }
        item.input();
        list[numOfItem] = item;
        numOfItem++;
        return true;
    }

    public void displayAll() {
        if (numOfItem == 0) return;

        Set<Class<?>> types = new HashSet<>();

        for (int i = 0; i < numOfItem; i++) {
            types.add(list[i].getClass());
        }

        System.out.println("\nYou have total " + numOfItem + " item: ");

        for (Class<?> type : types) {
            System.out.println("\n" + type.getSimpleName() + " item:");
            displayItemByType(type.getName());
        }
    }

    public Item findItem(String creator) {
        for (int i = 0; i < numOfItem; i++) {
            if (creator.equals(list[i].getCreator())) {
                System.out.println(list[i]);
                return list[i];
            }
        }

        System.out.println("\nItem not found!");
        return null;
    }

    public void displayItemByType(String type) {
        try {
            Class<?> t = Class.forName(type);

            Field[] arr1 = t.getSuperclass().getDeclaredFields();   //Parrent
            Field[] arr2 = t.getDeclaredFields();                   //Child

            Field[] fields = new Field[arr1.length + arr2.length];

            System.arraycopy(arr1, 0, fields, 0, arr1.length);
            System.arraycopy(arr2, 0, fields, arr1.length, arr2.length);

            lineSeperate(fields);

            for (Field field : fields) {
                System.out.printf("|" + Item.getCellSpace(), field.getName());
            }

            System.out.println("|");

            lineSeperate(fields);

            for (int i = 0; i < numOfItem; i++) {
                if (t.isInstance(list[i])) {
                    System.out.println(list[i].toString());
                    lineSeperate(fields);
                }
            }
        } catch (ClassNotFoundException _) {
        }
    }

    public void lineSeperate(Field[] column) {
        for (Field _ : column) {
            String line = String.format("+" + Item.getCellSpace(), "").replace(' ', '-');
            System.out.printf(line);
        }

        System.out.println("+");
    }
}
