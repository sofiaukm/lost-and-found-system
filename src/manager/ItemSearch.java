package manager;
 
import java.util.ArrayList;
import model.Item;
 
public class ItemSearch {
 
    public static ArrayList<Item> search(String keyword) {
        ArrayList<Item> results = new ArrayList<>();
        String key = keyword.trim().toLowerCase();
 
        for (Item item : ItemManager.getAllItems()) {
            if (item.getName().toLowerCase().contains(key)
                    || item.getDescription().toLowerCase().contains(key)
                    || item.getLocation().toLowerCase().contains(key)) {
                results.add(item);
            }
        }
        return results;
    }
 
    public static ArrayList<Item> search(String keyword, String category) {
        ArrayList<Item> results = new ArrayList<>();
 
        for (Item item : search(keyword)) {
            if (item.getCategory().equals(category)) {
                results.add(item);
            }
        }
        return results;
    }
}
