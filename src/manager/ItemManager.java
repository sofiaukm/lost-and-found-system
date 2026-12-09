package manager;

import java.util.ArrayList;
import model.Claim;
import model.FoundItem;
import model.Item;
import model.LostItem;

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

    public static void loadSampleData() {
        addItem(new LostItem("Black Wallet", "Others", "Cafeteria KIY", "20/11/2026",
                "Black leather wallet with student card", "ali"));
        addItem(new FoundItem("Blue Umbrella", "Others", "FTSM Lobby", "22/11/2026",
                "Foldable blue umbrella", "mira", "FTSM Office"));
        addItem(new FoundItem("Earbuds", "Electronics", "Library Level 2", "24/11/2026",
                "White earbuds in a round case", "mira", "Library Counter"));
        addItem(new LostItem("Backpack", "Bags", "Bus Stop KIY", "25/11/2026",
                "Grey backpack with laptop inside", "ali"));
    }
}