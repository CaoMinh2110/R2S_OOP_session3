package session3;

public class Item {
    protected String id;
    protected int value;
    protected String creator;

    public Item() {
    }

    public Item(String id, int value, String creator) {
        this.id = id;
        this.value = value;
        this.creator = creator;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getValue() {
        return value;
    }

    public void setValue(int value) {
        this.value = value;
    }

    public String getCreator() {
        return creator;
    }

    public void setCreator(String creator) {
        this.creator = creator;
    }

    public void input(){
        setId(InputHelper.inputString("\nEnter item ID: "));
        setValue(InputHelper.inputInt("Enter item value: "));
        setCreator(InputHelper.inputString("Enter item creator: "));
    }

    public static String getCellSpace(){
        return "%-20s";
    }

    @Override
    public String toString() {
        return String
                .format("|" + getCellSpace() +
                        "|" + getCellSpace() +
                        "|" + getCellSpace() +
                        "|", id, value, creator);
    }
}
