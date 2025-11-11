public class Contact {
    private String name;
    private int type; // 1=Personal, 2=Work
    private String phoneNumber;

    public Contact(String name, int type, String phoneNumber) {
        this.name = name;
        this.type = type;
        this.phoneNumber = phoneNumber;
    }

    public String getName() {
        return name;
    }

    public int getType() {
        return type;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    @Override
    public String toString() {
        String typeName = (type == 1) ? "Personal" : "Work";
        return "Name: " + name + ", Type: " + typeName + ", Phone: " + phoneNumber;
    }
}
