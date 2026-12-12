public class SmsNotificationService implements NotificationService {

    @Override
    public void send(String recipient, String message) {
        System.out.println("SMS yuborildi!");
        System.out.println("Telefon: " + recipient);
        System.out.println("Xabar: " + message);
    }
}