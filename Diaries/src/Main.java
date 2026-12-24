import java.util.Scanner;

public class Main {

    private static Scanner input = new Scanner(System.in);
    private static Diaries diaries = new Diaries();

    public static void main(String[] args) {
        mainMenu();

    }

        public static void mainMenu(){
            System.out.println(""" 
                      ============= DIARY APPLICATION ============
                                    1. Create Diary.
                                    2. Login.
                                    3. Delete Diary.
                                    4. Exit
            """);

            System.out.print("Choose an option: ");
            String choice = input.next();
            input.nextLine();

            switch (choice) {

                case "1" -> createDiary();

                case "2" -> login();

                case "3" -> deleteDiary();

                case "4" -> {
                    System.out.println("Thank you for using the Diary Application!");
                }

                default -> {
                    System.out.println("Invalid option. Try again.");
                    mainMenu();

                }

            }
        }

    private static void createDiary() {

        System.out.println("===== CREATE DIARY =====");

        System.out.print("Enter username: ");
        String username = input.nextLine();

        if (diaries.findByUsername(username) != null) {
            System.out.println("Username already exists.");
            mainMenu();
            return;
        }

        System.out.print("Enter password: ");
        String password = input.nextLine();

        diaries.add(username, password);

        System.out.println("Diary created successfully!");
        mainMenu();
    }

    private static void login() {

        System.out.println("===== LOGIN =====");

        System.out.print("Enter username: ");
        String username = input.nextLine();

        Diary diary = diaries.findByUsername(username);

        if (diary == null) {
            System.out.println("Diary does not exist.");
            mainMenu();
        }

        System.out.print("Enter password: ");
        String password = input.nextLine();

        try {
            diary.unlockDiary(password);
            diaryMenu(diary);

        } catch (IllegalArgumentException DEO) {
            System.out.println(DEO.getMessage());
        }
        mainMenu();
    }

    private static void deleteDiary() {

        System.out.println("======== DELETE DIARY =======");

        System.out.print("Enter username: ");
        String username = input.nextLine();

        Diary diary = diaries.findByUsername(username);

        if (diary == null) {
            System.out.println("Diary does not exist.");
        }

        System.out.print("Enter password: ");
        String password = input.nextLine();

        try {
            diary.unlockDiary(password);
            diary.lockDiary();

            diaries.delete(username, password);

        } catch (IllegalArgumentException DEO) {
            System.out.println(DEO.getMessage());
        }
        mainMenu();
    }

    private static void diaryMenu(Diary diary) {
            System.out.println("""
                        ============== DIARY MENU ===============
                            1. Unlock Diary.
                            2. Lock Diary.
                            3. Create Entry.
                            4. Update Entry.
                            5. Find Entry.
                            6. Delete Entry.
                            7. Number of Entries.
                            8. Logout.
            """);

            System.out.print("Choose an option: ");
            String choice = input.next();
            input.nextLine();

            switch (choice) {

                case "1" -> {
                    System.out.print("Enter password: ");
                    String password = input.nextLine();

                    try {
                        diary.unlockDiary(password);
                    } catch (IllegalArgumentException exception) {
                        System.out.println(exception.getMessage());
                    }
                }

                case "2" -> {
                    diary.lockDiary();
                    mainMenu();
                }

                case "3" -> createEntry(diary);

                case "4" -> updateEntry(diary);


                case "5" -> findEntry(diary);


                case "6" -> deleteEntry(diary);

                case "7" -> System.out.println(
                        "Total Entries: " + diary.numberOfEntries()
                );

                case "8" -> {
                    diary.lockDiary();
                    System.out.println("Logged out successfully!");
                    mainMenu();
                }

                default -> System.out.println("Invalid option. Try again.");
            }
        }

    private static void createEntry(Diary diary) {

        System.out.println("===== CREATE ENTRY =====");

        System.out.print("Enter title: ");
        String title = input.nextLine();

        System.out.print("Enter body: ");
        String body = input.nextLine();

        try {
            diary.createEntry(title, body);
            System.out.println("Entry created successfully!");

        } catch (IllegalArgumentException DEO) {
            System.out.println(DEO.getMessage());
        }
        diaryMenu(diary);
    }

    private static void updateEntry(Diary diary) {

        System.out.println("===== UPDATE ENTRY =====");

        System.out.print("Enter Entry ID: ");
        int id = input.nextInt();
        input.nextLine();

        System.out.print("Enter new title: ");
        String title = input.nextLine();

        System.out.print("Enter new body: ");
        String body = input.nextLine();

        try {
            diary.updateEntry(id, title, body);

        } catch (IllegalArgumentException exception) {
            System.out.println(exception.getMessage());
        }
        diaryMenu(diary);
    }

    private static void findEntry(Diary diary) {

        System.out.println("===== FIND ENTRY =====");

        System.out.print("Enter Entry ID: ");
        int id = input.nextInt();
        input.nextLine();

        try {
            Entry entry = diary.findEntryById(id);

            if (entry != null) {

                System.out.println("Entry Found!");
                System.out.println("ID: " + entry.getId());
                System.out.println("Title: " + entry.getTitle());
                System.out.println("Body: " + entry.getBody());

            } else {
                System.out.println("Entry not found.");
            }

        } catch (IllegalArgumentException DEO) {
            System.out.println(DEO.getMessage());
        }
        diaryMenu(diary);
    }

    private static void deleteEntry(Diary diary) {

        System.out.println("===== DELETE ENTRY =====");

        System.out.print("Enter Entry ID: ");
        int id = input.nextInt();
        input.nextLine();

        try {
            diary.deleteEntry(id);

        } catch (IllegalArgumentException DEO) {
            System.out.println(DEO.getMessage());
        }
        diaryMenu(diary);
    }
}