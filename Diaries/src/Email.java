public class Email extends Notification{

    public Email(String message){
        super(message);
    }

    @Override
    public void sendMessage() {
        System.out.println("Sending Email...");
        System.out.println("Email: " + message);
        System.out.println("Email sent successfully!");
    }
}
