//import org.junit.jupiter.api.Test;
//
//import static org.junit.jupiter.api.Assertions.assertTrue;
//
//public class Notification {
//
//    @Test
//    public void testThatICanSendNotificationThroughSms() {
//        Notification notification = new SMS("DEO via SMS");
//
//        assertTrue((SMS)  notification.sendMessage());
//    }
//
//    @Test
//    public void testThatICanSendNotificationThroughEmail() {
//        Notification notification = new Email("DEO via Email");
//
//        assertTrue((Email) notification.sendMessage());
//    }
//
//    @Test
//    public void testThatICanSendNotificationThroughPushNotification() {
//        Notification notification = new PushNotification("DEO via Push Notification");
//
//        assertTrue((PushNotification) notification.sendMessage());
//    }
//}