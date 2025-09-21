import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {

        ArrayList<Item> inventory = new ArrayList<>();

        inventory.add(new Item(1, "Laptop", 1200.50, "Electronics"));
        inventory.add(new Item(2, "Headphones", 150.00, "Electronics"));
        inventory.add(new Item(3, "Coffee Mug", 12.75, "Kitchen"));
        inventory.add(new Item(4, "Smartphone", 999.99, "Electronics"));

        System.out.println("All items in inventory:");
        for (Item item : inventory) {
            System.out.println(item);
        }

        Item mostExpensive = inventory.get(0);
        for (Item item : inventory) {
            if (item.price > mostExpensive.price) {
                mostExpensive = item;
            }
        }
        System.out.println("\nMost expensive item:");
        System.out.println(mostExpensive);

        int idToRemove = 2;
        inventory.removeIf(item -> item.id == idToRemove);

        System.out.println("\nInventory after removing item with ID " + idToRemove + ":");
        for (Item item : inventory) {
            System.out.println(item);
        }

    }
}