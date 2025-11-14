import java.io.*;
import java.util.ArrayList;

public class PhoneBook {
    private ArrayList<Contact> list;
    private final String storage = "data_contacts.txt";

    public PhoneBook() {
        list = new ArrayList<>();
        loadFromFile();
    }

    public void insert(Contact person) {
        list.add(person);
        writeToFile();
        System.out.println("Entry added.");
    }

    public void find(String key) {
        boolean exists = false;
        for (Contact ct : list) {
            if (ct.getName().equalsIgnoreCase(key)) {
                System.out.println(ct);
                exists = true;
            }
        }
        if (!exists) {
            System.out.println("No matching entry found.");
        }
    }

    public void remove(String key) {
        boolean deleted = list.removeIf(ct -> ct.getName().equalsIgnoreCase(key));
        if (deleted) {
            writeToFile();
            System.out.println("Entry removed.");
        } else {
            System.out.println("No matching entry found.");
        }
    }

    public void showAll() {
        if (list.isEmpty()) {
            System.out.println("No entries available.");
            return;
        }
        System.out.println("---- CONTACT LIST ----");
        for (Contact ct : list) {
            System.out.println(ct);
        }
    }

    private void writeToFile() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(storage))) {
            for (Contact ct : list) {
                bw.write(ct.getName() + "," + ct.getType() + "," + ct.getPhoneNumber());
                bw.newLine();
            }
        } catch (IOException ex) {
            System.out.println("Unable to save: " + ex.getMessage());
        }
    }

    private void loadFromFile() {
        File f = new File(storage);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String ln;
            while ((ln = br.readLine()) != null) {
                String[] info = ln.split(",");
                if (info.length == 3) {
                    String nm = info[0];
                    int tp = Integer.parseInt(info[1]);
                    String ph = info[2];
                    list.add(new Contact(nm, tp, ph));
                }
            }
        } catch (IOException ex) {
            System.out.println("Unable to load: " + ex.getMessage());
        }
    }
}
