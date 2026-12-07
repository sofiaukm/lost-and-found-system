package manager;

import java.util.ArrayList;
import model.Claim;
import model.Item;

public class ItemManager {
    private static ArrayList<Item> items = new ArrayList<>();
    private static ArrayList<Claim> claims = new ArrayList<>();

    public static void addItem(Item item) {
        items.add(item);
    }

    public static ArrayList<Item> getAllItems() {
        return items;
    }

    public static ArrayList<Item> getItemsByStatus(String status) {
        ArrayList<Item> results = new ArrayList<>();
        for (Item item : items) {
            if (item.getStatus().equals(status)) {
                results.add(item);
            }
        }
        return results;
    }

    public static Item findById(int id) {
        for (Item item : items) {
            if (item.getId() == id) {
                return item;
            }
        }
        return null;
    }

    public static void removeItem(Item item) {
        items.remove(item);
    }

    public static void addClaim(Claim claim) {
        claims.add(claim);
    }

    public static Claim getClaimFor(Item item) {
        for (Claim claim : claims) {
            if (claim.getItem() == item) {
                return claim;
            }
        }
        return null;
    }

    public static void removeClaim(Claim claim) {
        claims.remove(claim);
    }
}