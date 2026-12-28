/**
 * GameShop.java
 *
 * Name:       Güngör Efe Özkaya
 * Student ID: 220444012
 */

import game.inventory.Inventory;
import game.inventory.Item;

public class GameShop {

    public static void main(String[] args) {

        Inventory shop = new Inventory();

        Item racer = new Item("Galaxy Racer", "Racing", 12, "GR-4421");
        Item realm = new Item("Shadow Realm", "RPG", 5, "SR-8873");
        Item legends = new Item("Pixel Legends", "Strategy", 3, "PL-0091");

        shop.addItem(racer);
        shop.addItem(realm);
        shop.addItem(legends);

        shop.displayAll();
        System.out.println();

        racer.sell(4);
        realm.sell(6); // only 5 in stock, gives a warning
        System.out.println();

        shop.displayAll();
        System.out.println();

        shop.auditSerialCodes();

        // System.out.println(racer.getSerialCode());
        // This does not compile because getSerialCode() is package-private
        // and GameShop is not in the game.inventory package.
    }
}
