import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        PhoneBook directory = new PhoneBook();

        while (true) {
            System.out.println("\n===== CONTACT MENU =====");
            System.out.println("1. Add Entry");
            System.out.println("2. Search Entry");
            System.out.println("3. Remove Entry");
            System.out.println("4. Show All");
            System.out.println("5. Quit");
            System.out.print("Select option: ");

            int option = input.nextInt();
            input.nextLine();

            switch (option) {
                case 1:
                    System.out.print("Name: ");
                    String nm = input.nextLine();
                    System.out.print("Type (1=>Personal, 2=>Work): ");
                    int tp = input.nextInt();
                    input.nextLine();
                    System.out.print("Phone: ");
                    String ph = input.nextLine();
                    directory.insert(new Contact(nm, tp, ph));
                    break;

                case 2:
                    System.out.print("Search name: ");
                    String key = input.nextLine();
                    directory.find(key);
                    break;

                case 3:
                    System.out.print("Name to remove: ");
                    String del = input.nextLine();
                    directory.remove(del);
                    break;

                case 4:
                    directory.showAll();
                    break;

                case 5:
                    System.out.println("Closing program...");
                    System.exit(0);

                default:
                    System.out.println("Invalid option.");
            }
        }
    }
}
