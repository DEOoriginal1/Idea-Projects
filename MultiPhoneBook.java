import java.util.Scanner;

public class PhonebookSystem {

    static Scanner input = new Scanner(System.in);

    static String[] usernames;
    static String[] passwords;
    static String[] fullNames;
    static String[] emails;
    static String[] profilePhones;

    static String[][] contactNames;
    static String[][] contactPhones;
    static String[][] contactEmails;

    static int[] contactCounts;
    static int[] contactLimits;

    static int userCount = 0;
    static int MAX_USERS;
    static int MAX_CONTACTS;

    static boolean running = true;

    public static void main(String[] args) {

        System.out.println("===== PHONEBOOK SYSTEM SETUP =====");

        MAX_USERS = readInt("Enter maximum number of users (minimum 2): ");

        while (MAX_USERS < 2) {
            System.out.println("You must allow at least 2 users.");
            MAX_USERS = readInt("Enter maximum number of users: ");
        }

        MAX_CONTACTS = readInt("Enter maximum contacts per user (minimum 2): ");

        while (MAX_CONTACTS < 2) {
            System.out.println("You must allow at least 2 contacts.");
            MAX_CONTACTS = readInt("Enter maximum contacts per user: ");
        }

        usernames = new String[MAX_USERS];
        passwords = new String[MAX_USERS];
        fullNames = new String[MAX_USERS];
        emails = new String[MAX_USERS];
        profilePhones = new String[MAX_USERS];

        contactNames = new String[MAX_USERS][MAX_CONTACTS];
        contactPhones = new String[MAX_USERS][MAX_CONTACTS];
        contactEmails = new String[MAX_USERS][MAX_CONTACTS];

        contactCounts = new int[MAX_USERS];
        contactLimits = new int[MAX_USERS];

        createDefaultUsers();

        while (running) {

            System.out.println("""\n===== PHONEBOOK SYSTEM =====
                                   1. Login.
                                   2. Register.
                                   0. Exit.
           """);

            int choice = readInt("Choose an option: ");

            switch (choice) {

                case 1 -> {
                    int userIndex = login();

                    if (userIndex != -1) {
                        phonebookMenu(userIndex);
                    }
                }

                case 2 -> registerUser();

                case 0 -> {
                    running = false;
                    System.out.println("Thank you for using the Phonebook System.");
                }

                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    public static void createDefaultUsers() {

        usernames[0] = "ada";
        passwords[0] = "ada123";
        fullNames[0] = "Ada";
        emails[0] = "ada@gmail.com";
        profilePhones[0] = "08012345678";

        contactNames[0][0] = "Mama";
        contactPhones[0][0] = "08011112222";
        contactEmails[0][0] = "mama@gmail.com";

        contactNames[0][1] = "David";
        contactPhones[0][1] = "08033334444";
        contactEmails[0][1] = "david@gmail.com";

        contactCounts[0] = 2;
        contactLimits[0] = MAX_CONTACTS;

        usernames[1] = "chidi";
        passwords[1] = "chidi123";
        fullNames[1] = "Chidi";
        emails[1] = "chidi@gmail.com";
        profilePhones[1] = "08087654321";

        contactNames[1][0] = "Dad";
        contactPhones[1][0] = "08055556666";
        contactEmails[1][0] = "dad@gmail.com";

        contactNames[1][1] = "Tunde";
        contactPhones[1][1] = "08077778888";
        contactEmails[1][1] = "tunde@gmail.com";

        contactCounts[1] = 2;
        contactLimits[1] = MAX_CONTACTS;

        userCount = 2;
    }

    public static int login() {

        System.out.println("\n===== LOGIN =====");

        String username = readNonEmpty("Enter username: ");
        String password = readNonEmpty("Enter password: ");

        for (int index = 0; index < userCount; index++) {

            if (usernames[index].equals(username)
                    && passwords[index].equals(password)) {

                System.out.println("\nLogin successful!");
                System.out.println("Welcome, " + fullNames[index] + "!");

                return index;
            }
        }

        System.out.println("Invalid username or password.");
        return -1;
    }

    public static void registerUser() {

        if (userCount >= MAX_USERS) {
            System.out.println("User capacity has been reached.");
            return;
        }

        System.out.println("\n===== USER REGISTRATION =====");

        String username = readNonEmpty("Enter username: ");

        for (int index = 0; index < userCount; index++) {

            if (usernames[index].equals(username)) {
                System.out.println("Username already exists.");
                return;
            }
        }

        String password = readNonEmpty("Enter password: ");
        String fullName = readNonEmpty("Enter full name: ");
        String email = readNonEmpty("Enter email address: ");
        String phone = readNonEmpty("Enter phone number: ");

        int capacity = readInt("Enter your phonebook capacity (1 to "
                + MAX_CONTACTS + "): ");

        while (capacity < 1 || capacity > MAX_CONTACTS) {
            System.out.println("Invalid contact capacity.");
            capacity = readInt("Enter a value between 1 and "
                    + MAX_CONTACTS + ": ");
        }

        usernames[userCount] = username;
        passwords[userCount] = password;
        fullNames[userCount] = fullName;
        emails[userCount] = email;
        profilePhones[userCount] = phone;

        contactCounts[userCount] = 0;
        contactLimits[userCount] = capacity;

        userCount++;

        System.out.println("Registration successful!");
    }

    public static void phonebookMenu(int userIndex) {

        boolean menuRunning = true;

        while (menuRunning && running) {

            System.out.println("""\n===== MY PHONEBOOK =====
                                   1. View Contacts.
                                   2. View Contact Details.
                                   3. Add Contact.
                                   4. Search Contact.
                                   5. Edit Contact.
                                   6. Delete Contact.
                                   7. View Profile.
                                   8. Update Profile.
                                   9. Logout.
                                   0. Exit Application.
                                   """);

            int choice = readInt("Choose an option: ");

            switch (choice) {

                case 1 -> viewContacts(userIndex);

                case 2 -> viewContactDetails(userIndex);

                case 3 -> addContact(userIndex);

                case 4 -> searchContact(userIndex);

                case 5 -> editContact(userIndex);

                case 6 -> deleteContact(userIndex);

                case 7 -> viewProfile(userIndex);

                case 8 -> updateProfile(userIndex);

                case 9 -> {
                    menuRunning = false;
                    System.out.println("You have logged out successfully.");
                }

                case 0 -> {
                    menuRunning = false;
                    running = false;
                    System.out.println("Thank you for using the Phonebook System.");
                }

                default -> System.out.println("Invalid option. Try again.");
            }
        }
    }

    public static void viewContacts(int userIndex) {

        System.out.println("\n===== " + fullNames[userIndex].toUpperCase()
                + "'S CONTACTS =====");

        if (contactCounts[userIndex] == 0) {
            System.out.println("Your phonebook is empty.");
            return;
        }

        for (int index = 0; index < contactCounts[userIndex]; index++) {

            System.out.println((index + 1) + ". "
                    + contactNames[userIndex][index]);
        }
    }

    public static void viewContactDetails(int userIndex) {

        if (contactCounts[userIndex] == 0) {
            System.out.println("Your phonebook is empty.");
            return;
        }

        viewContacts(userIndex);

        int position = readInt("Enter contact position: ");

        if (position < 1 || position > contactCounts[userIndex]) {
            System.out.println("Invalid contact position.");
            return;
        }

        int selectedIndex = position - 1;

        System.out.println("\n===== CONTACT DETAILS =====");
        System.out.println("Name: " + contactNames[userIndex][selectedIndex]);
        System.out.println("Phone: " + contactPhones[userIndex][selectedIndex]);

        if (contactEmails[userIndex][selectedIndex] == null
                || contactEmails[userIndex][selectedIndex].isEmpty()) {

            System.out.println("Email: Not provided");

        } else {

            System.out.println("Email: " + contactEmails[userIndex][selectedIndex]);
        }
    }

    public static void addContact(int userIndex) {

        if (contactCounts[userIndex] >= contactLimits[userIndex]) {
            System.out.println("Your phonebook is full.");
            return;
        }

        System.out.println("\n===== ADD CONTACT =====");

        String name = readNonEmpty("Enter contact name: ");
        String phone = readNonEmpty("Enter phone number: ");

        for (int index = 0; index < contactCounts[userIndex]; index++) {

            if (contactPhones[userIndex][index].equals(phone)) {
                System.out.println("This phone number already exists.");
                return;
            }
        }

        System.out.print("Enter email address (optional): ");
        String email = input.nextLine().trim();

        int position = contactCounts[userIndex];

        contactNames[userIndex][position] = name;
        contactPhones[userIndex][position] = phone;
        contactEmails[userIndex][position] = email;

        contactCounts[userIndex]++;

        System.out.println("Contact added successfully.");
    }

    public static void searchContact(int userIndex) {

        if (contactCounts[userIndex] == 0) {
            System.out.println("Your phonebook is empty.");
            return;
        }

        System.out.println("\n===== SEARCH CONTACT =====");
        System.out.println("1. Search by Name");
        System.out.println("2. Search by Phone Number");

        int choice = readInt("Choose search method: ");

        if (choice != 1 && choice != 2) {
            System.out.println("Invalid search option.");
            return;
        }

        String search = readNonEmpty("Enter search value: ");

        boolean found = false;

        for (int index = 0; index < contactCounts[userIndex]; index++) {

            boolean matches = false;

            if (choice == 1) {
                matches = contactNames[userIndex][index]
                        .toLowerCase()
                        .contains(search.toLowerCase());
            } else if (choice == 2) {
                matches = contactPhones[userIndex][index].equals(search);
            }

            if (matches) {

                found = true;

                System.out.println("\nContact found!");
                System.out.println("Position: " + (index + 1));
                System.out.println("Name: " + contactNames[userIndex][index]);
                System.out.println("Phone: " + contactPhones[userIndex][index]);

                if (contactEmails[userIndex][index] == null
                        || contactEmails[userIndex][index].isEmpty()) {

                    System.out.println("Email: Not provided");

                } else {

                    System.out.println("Email: " + contactEmails[userIndex][index]);
                }
            }
        }

        if (!found) {
            System.out.println("No matching contact found.");
        }
    }

    public static void editContact(int userIndex) {

        if (contactCounts[userIndex] == 0) {
            System.out.println("Your phonebook is empty.");
            return;
        }

        viewContacts(userIndex);

        int position = readInt("Enter contact position to edit: ");

        if (position < 1 || position > contactCounts[userIndex]) {
            System.out.println("Invalid contact position.");
            return;
        }

        int selectedIndex = position - 1;

        String newName = readNonEmpty("Enter new name: ");
        String newPhone = readNonEmpty("Enter new phone number: ");

        for (int index = 0; index < contactCounts[userIndex]; index++) {

            if (index != selectedIndex
                    && contactPhones[userIndex][index].equals(newPhone)) {

                System.out.println("This phone number already belongs to another contact.");
                return;
            }
        }

        System.out.print("Enter new email address (optional): ");
        String newEmail = input.nextLine().trim();

        contactNames[userIndex][selectedIndex] = newName;
        contactPhones[userIndex][selectedIndex] = newPhone;
        contactEmails[userIndex][selectedIndex] = newEmail;

        System.out.println("Contact updated successfully.");
    }

    public static void deleteContact(int userIndex) {

        if (contactCounts[userIndex] == 0) {
            System.out.println("Your phonebook is empty.");
            return;
        }

        viewContacts(userIndex);

        int position = readInt("Enter contact position to delete: ");

        if (position < 1 || position > contactCounts[userIndex]) {
            System.out.println("Invalid contact position.");
            return;
        }

        int selectedIndex = position - 1;

        for (int index = selectedIndex;
             index < contactCounts[userIndex] - 1; index++) {

            contactNames[userIndex][index] = contactNames[userIndex][index + 1];
            contactPhones[userIndex][index] = contactPhones[userIndex][index + 1];
            contactEmails[userIndex][index] = contactEmails[userIndex][index + 1];
        }

        int lastIndex = contactCounts[userIndex] - 1;

        contactNames[userIndex][lastIndex] = null;
        contactPhones[userIndex][lastIndex] = null;
        contactEmails[userIndex][lastIndex] = null;

        contactCounts[userIndex]--;

        System.out.println("Contact deleted successfully.");
    }

    public static void viewProfile(int userIndex) {

        System.out.println("\n===== USER PROFILE =====");

        System.out.println("Username: " + usernames[userIndex]);
        System.out.println("Full Name: " + fullNames[userIndex]);
        System.out.println("Email: " + emails[userIndex]);
        System.out.println("Phone: " + profilePhones[userIndex]);

        System.out.println("Contact Capacity: "
                + contactLimits[userIndex]);

        System.out.println("Saved Contacts: "
                + contactCounts[userIndex]);
    }

    public static void updateProfile(int userIndex) {

        System.out.println("\n===== UPDATE PROFILE =====");

        String newName = readNonEmpty("Enter new full name: ");
        String newEmail = readNonEmpty("Enter new email address: ");
        String newPhone = readNonEmpty("Enter new phone number: ");

        fullNames[userIndex] = newName;
        emails[userIndex] = newEmail;
        profilePhones[userIndex] = newPhone;

        System.out.println("Profile updated successfully.");
    }

    public static String readNonEmpty(String message) {

        System.out.print(message);
        String value = input.nextLine().trim();

        while (value.isEmpty()) {
            System.out.println("This field cannot be empty.");
            System.out.print(message);
            value = input.nextLine().trim();
        }

        return value;
    }

    public static int readInt(String message) {

        while (true) {

            System.out.print(message);
            String value = input.nextLine().trim();

            try {
                return Integer.parseInt(value);

            } catch (NumberFormatException e) {
                System.out.println("Please enter a valid number.");
            }
        }
    }
}
