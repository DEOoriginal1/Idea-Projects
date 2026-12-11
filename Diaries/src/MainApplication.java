import java.util.Scanner;
public class MainApplication {
    static Scanner input = new Scanner(System.in);
    public static void main(String[] args){
        mainMenu();
    }

    private static void mainMenu(){
        String mainMenu = """
                
                
                
                ===================================================
                    WHAT WOULD YOU LIKE TO DO?
                    1. Send Message via SMS.
                    2. Send Message via Email.
                    3. Send Message via Push Notification.
                    4. End.
                ===================================================
                """;
        System.out.println(mainMenu);
        System.out.println("Choose from the option above: ");
        String mainMenuChoice = input.nextLine();;

        switch (mainMenuChoice){
            case "1" -> {
                smsMessage();
            }
            case "2" -> {
                emailMessage();
            }
            case "3" -> {
                pushMessage();
            }
            case "4" ->{
                System.out.println("Program terminated!!!");
            }
            default -> {
                System.out.println("Try again");
                mainMenu();
            }
        }
    }

    private static void smsMessage(){
        System.out.println("Enter your message:");
        String message = input.nextLine();
        Notification notification = new SMS(message);
        notification.sendMessage();
        mainMenu();

    }

    private static void emailMessage(){
        System.out.println("Enter your message:");
        String message = input.nextLine();
        Notification notification = new Email(message);
        notification.sendMessage();
        mainMenu();
    }

    private static void pushMessage(){
        System.out.println("Enter your message:");
        String message = input.nextLine();
        Notification notification = new PushNotification(message);
        notification.sendMessage();
        mainMenu();
    }
    
}
