import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        String userChoice = """

               What would like to do?
               ========================================
               1. Turn Off the Switch.
               2. Put the Switch on AutoOff.
               3. Put the Switch on AutoOn.
               4. Turn On the Switch.
               5. End.
               ========================================

               """;

        System.out.println("Enter a Number: ");
        String choice = input.nextLine();


        Button button = new Button();

        while(true){
            switch(choice){
                case "1" -> {
                    button.changeState();
                }
                case "2" -> {
                    button.changeState();
                }
                case "3" -> {
                    button.changeState();
                }
                case "4" -> {
                    button.changeState();
                }
                case "5" -> {
                    break;
                }
                default -> continue;


            }
        }

    }





}
