public class Main {
    public static void main(String[] args) {
        NotificationService notificationService;

        notificationService = new EmailNotification();
        notificationService.sendNotification("Hello there! From email notification.");   

        notificationService = new SMSNotification();
        notificationService.sendNotification("Hello there! From SMS notification.");     

        notificationService = new PushNotification();
        notificationService.sendNotification("Hello there! From push notification.");
    }
}
