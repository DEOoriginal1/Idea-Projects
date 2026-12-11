import java.util.Scanner;

public class Main {
    static Scanner input = new Scanner(System.in);
    static Diary diary = new Diary("Deo", "8381");
    public static void main(String[] args) {


        mainMenu();
        System.out.print("Choose from the option Above: ");
        int mainMenuChoice = input.nextInt();

        switch (mainMenuChoice) {
            case 1: createEntry();
        }
    }

    private static void mainMenu(){
        String mainMenu =  """
         ----------------------------------------
                         1. Create An Entry
                         2. Update An Entry
                         3. Lock Diary
                         4. 
                         5. Delete Entry
                         6. Find Entry by ID
                         7. Update Entry
                         0. Exit
                        ----------------------------------------
                    """;
            System.out.println(mainMenu);
    }

    private static  void createEntry(){
        diary.unlockDiary("8381");

        System.out.print("Enter title for your entry: ");
        String title = input.next();

        System.out.print("Enter body for this title: " + title + " ");
        String body = input.nextLine();

        diary.createEntry(title, body);
        System.out.println("Entry: " + title + " created successfully");
        mainMenu();
    }




}