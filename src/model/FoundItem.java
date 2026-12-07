package model;

public class FoundItem extends Item {
    protected String dropOffPoint;

    public FoundItem(String name, String category, String location, String date,
                     String description, String reportedBy, String dropOffPoint) {
        super(name, category, location, date, description, Item.FOUND, reportedBy);
        this.dropOffPoint = dropOffPoint;
    }

    public String getDropOffPoint() {
        return dropOffPoint;
    }

    @Override
    public String getType() {
        return "Found";
    }
}