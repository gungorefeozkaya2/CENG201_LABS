/**
 * Inventory.java
 *
 * Name:       Güngör Efe Özkaya
 * Student ID: 220444012
 */

package game.inventory;

public class Inventory {

    private Item[] items;
    private int count;

    public Inventory() {
        items = new Item[10];
        count = 0;
    }

    public void addItem(Item item) {
        if (count == items.length) {
            System.out.println("Inventory is full.");
            return;
        }
        items[count] = item;
        count++;
    }

    public void displayAll() {
        System.out.println("--- Inventory Listing ---");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-15s | %-8s | Stock: %d%n", items[i].getName(), items[i].getGenre(), items[i].getStockCount());
        }
    }

    // works because Item is in the same package
    public void auditSerialCodes() {
        System.out.println("--- Serial Code Audit ---");
        for (int i = 0; i < count; i++) {
            System.out.printf("%-15s -> %s%n", items[i].getName(), items[i].getSerialCode());
        }
    }
}
