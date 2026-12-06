
package model;

public class Item {

    public static final String LOST = "Lost";
    public static final String FOUND = "Found";
    public static final String CLAIM_PENDING = "Claim Pending";
    public static final String RETURNED = "Returned";

    public static final String[] CATEGORIES = {
        "Electronics",
        "Cards/ID",
        "Bags",
        "Others"
    };

    private static int nextId = 1;

    private int id;
    private String name;
    private String category;
    private String location;
    private String date;
    private String description;
    private String status;
    private String reportedBy;

    public Item() {
        this("Unknown", "Others", "-", "-", "-", LOST, "-");
    }

    public Item(String name, String category, String location,
                String date, String description, String status,
                String reportedBy) {

        this.id = nextId++;
        this.name = name;
        this.category = category;
        this.location = location;
        this.date = date;
        this.description = description;
        this.reportedBy = reportedBy;

        setStatus(status);
    }

    public String getType() {
        return "Item";
    }

    public void setStatus(String status) {

        if (status.equals(LOST)
                || status.equals(FOUND)
                || status.equals(CLAIM_PENDING)
                || status.equals(RETURNED)) {

            this.status = status;
        }
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public String getLocation() {
        return location;
    }

    public String getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public String getStatus() {
        return status;
    }

    public String getReportedBy() {
        return reportedBy;
    }

    @Override
    public String toString() {
        return "#" + id + " " + name + " (" + status + ")";
    }
}
