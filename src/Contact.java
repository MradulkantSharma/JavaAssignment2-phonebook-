public class Contact {
    private String label;
    private int category;
    private String number;

    public Contact(String label, int category, String number) {
        this.label = label;
        this.category = category;
        this.number = number;
    }

    public String getName() {
        return label;
    }

    public int getType() {
        return category;
    }

    public String getPhoneNumber() {
        return number;
    }

    @Override
    public String toString() {
        String catName = (category == 1) ? "Personal" : "Work";
        return "Name: " + label + ", Type: " + catName + ", Phone: " + number;
    }
}
