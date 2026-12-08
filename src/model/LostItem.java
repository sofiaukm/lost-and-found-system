package model;

public class LostItem extends Item {
    public LostItem(String name, String category, String location, String date,
                    String description, String reportedBy) {
        super(name, category, location, date, description, Item.LOST, reportedBy);
    }

    @Override
    public String getType() {
        return "Lost";
    }
}