public class SMS extends Notification {

    public SMS (String message){
       super(message);
    }

    @Override
    public void sendMessage() {
        System.out.println("Sending SMS...");
        System.out.println("Message: " + message);
        System.out.println("SMS notification sent successfully!");
    }
}
