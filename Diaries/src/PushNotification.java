public class PushNotification extends Notification{

    public PushNotification(String message){
        super(message);
    }

    @Override
    public void sendMessage() {
        System.out.println("Sending Push Notification...");
        System.out.println("Message: " + message);
        System.out.println("Push notification sent successfully!");
    }

}
