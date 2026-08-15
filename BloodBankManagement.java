import java.util.ArrayList;
import java.util.Scanner;

class Donor {
    private int id;
    private String name;
    private int age;
    private String bloodGroup;
    private String phone;

    public Donor(int id, String name, int age, String bloodGroup, String phone) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.bloodGroup = bloodGroup;
        this.phone = phone;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    @Override
    public String toString() {
        return "ID: " + id +
                " | Name: " + name +
                " | Age: " + age +
                " | Blood Group: " + bloodGroup +
                " | Phone: " + phone;
    }
}

class BloodUnit {
    private String bloodGroup;
    private int quantity;

    public BloodUnit(String bloodGroup, int quantity) {
        this.bloodGroup = bloodGroup;
        this.quantity = quantity;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public int getQuantity() {
        return quantity;
    }

    public void addQuantity(int quantity) {
        this.quantity += quantity;
    }

    public boolean removeQuantity(int quantity) {
        if (this.quantity >= quantity) {
            this.quantity -= quantity;
            return true;
        }
        return false;
    }
}

public class BloodBankManagement {

    static Scanner scanner = new Scanner(System.in);

    static ArrayList<Donor> donors = new ArrayList<>();
    static ArrayList<BloodUnit> bloodBank = new ArrayList<>();

    static int donorId = 1;

    public static void main(String[] args) {

        initializeBloodBank();

        while (true) {

            System.out.println("\n=================================");
            System.out.println("      BLOOD BANK MANAGEMENT");
            System.out.println("=================================");
            System.out.println("1. Register Donor");
            System.out.println("2. View Donors");
            System.out.println("3. Add Blood");
            System.out.println("4. View Blood Stock");
            System.out.println("5. Search Blood");
            System.out.println("6. Request Blood");
            System.out.println("7. Exit");
            System.out.println("=================================");

            System.out.print("Enter your choice: ");
            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    registerDonor();
                    break;

                case 2:
                    viewDonors();
                    break;

                case 3:
                    addBlood();
                    break;

                case 4:
                    viewBloodStock();
                    break;

                case 5:
                    searchBlood();
                    break;

                case 6:
                    requestBlood();
                    break;

                case 7:
                    System.out.println("Thank you for using Blood Bank Management System.");
                    scanner.close();
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }

    static void initializeBloodBank() {

        String[] groups = {
                "A+", "A-",
                "B+", "B-",
                "AB+", "AB-",
                "O+", "O-"
        };

        for (String group : groups) {
            bloodBank.add(new BloodUnit(group, 0));
        }
    }

    static void registerDonor() {

        System.out.println("\n--- Register Donor ---");

        System.out.print("Enter donor name: ");
        String name = scanner.nextLine();

        System.out.print("Enter age: ");
        int age = scanner.nextInt();
        scanner.nextLine();

        if (age < 18) {
            System.out.println("Donor must be at least 18 years old.");
            return;
        }

        System.out.print("Enter blood group: ");
        String bloodGroup = scanner.nextLine().toUpperCase();

        if (!isValidBloodGroup(bloodGroup)) {
            System.out.println("Invalid blood group!");
            return;
        }

        System.out.print("Enter phone number: ");
        String phone = scanner.nextLine();

        Donor donor = new Donor(
                donorId++,
                name,
                age,
                bloodGroup,
                phone
        );

        donors.add(donor);

        System.out.println("Donor registered successfully!");
        System.out.println("Donor ID: " + donor.getId());
    }

    static void viewDonors() {

        System.out.println("\n--- Donor List ---");

        if (donors.isEmpty()) {
            System.out.println("No donors registered.");
            return;
        }

        for (Donor donor : donors) {
            System.out.println(donor);
        }
    }

    static void addBlood() {

        System.out.println("\n--- Add Blood ---");

        System.out.print("Enter blood group: ");
        String bloodGroup = scanner.nextLine().toUpperCase();

        if (!isValidBloodGroup(bloodGroup)) {
            System.out.println("Invalid blood group!");
            return;
        }

        System.out.print("Enter quantity (units): ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        BloodUnit blood = findBloodGroup(bloodGroup);

        if (blood != null) {
            blood.addQuantity(quantity);
            System.out.println(
                    quantity + " unit(s) of " +
                    bloodGroup +
                    " added successfully."
            );
        }
    }

    static void viewBloodStock() {

        System.out.println("\n--- Blood Stock ---");

        for (BloodUnit blood : bloodBank) {
            System.out.println(
                    blood.getBloodGroup() +
                    " : " +
                    blood.getQuantity() +
                    " unit(s)"
            );
        }
    }

    static void searchBlood() {

        System.out.println("\n--- Search Blood ---");

        System.out.print("Enter blood group: ");
        String bloodGroup = scanner.nextLine().toUpperCase();

        if (!isValidBloodGroup(bloodGroup)) {
            System.out.println("Invalid blood group!");
            return;
        }

        BloodUnit blood = findBloodGroup(bloodGroup);

        if (blood != null) {
            System.out.println(
                    "Blood Group: " + blood.getBloodGroup()
            );

            System.out.println(
                    "Available Units: " + blood.getQuantity()
            );
        }
    }

    static void requestBlood() {

        System.out.println("\n--- Request Blood ---");

        System.out.print("Enter blood group: ");
        String bloodGroup = scanner.nextLine().toUpperCase();

        if (!isValidBloodGroup(bloodGroup)) {
            System.out.println("Invalid blood group!");
            return;
        }

        System.out.print("Enter required quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than zero.");
            return;
        }

        BloodUnit blood = findBloodGroup(bloodGroup);

        if (blood != null) {

            if (blood.removeQuantity(quantity)) {

                System.out.println(
                        "Blood request approved!"
                );

                System.out.println(
                        quantity + " unit(s) of " +
                        bloodGroup +
                        " issued."
                );

            } else {

                System.out.println(
                        "Insufficient blood stock."
                );

                System.out.println(
                        "Available: " +
                        blood.getQuantity() +
                        " unit(s)"
                );
            }
        }
    }

    static BloodUnit findBloodGroup(String bloodGroup) {

        for (BloodUnit blood : bloodBank) {

            if (blood.getBloodGroup().equals(bloodGroup)) {
                return blood;
            }
        }

        return null;
    }

    static boolean isValidBloodGroup(String bloodGroup) {

        String[] validGroups = {
                "A+", "A-",
                "B+", "B-",
                "AB+", "AB-",
                "O+", "O-"
        };

        for (String group : validGroups) {

            if (group.equals(bloodGroup)) {
                return true;
            }
        }

        return false;
    }
}