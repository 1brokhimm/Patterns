public class Main {

    public static void main(String[] args) {


        NotificationService sms =
                new SmsNotificationService();

        NotificationManager smsManager =
                new NotificationManager(sms);

        smsManager.sendNotification(
                "+998901234567",
                "Salom! Bu SMS xabar."
        );


        System.out.println("----------------------");



        TelegramClient telegramClient =
                new TelegramClient();

        NotificationService telegram =
                new TelegramAdapter(telegramClient);

        NotificationManager telegramManager =
                new NotificationManager(telegram);

        telegramManager.sendNotification(
                "123456789",
                "Salom! Bu Telegram xabar."
        );


        System.out.println("----------------------");



        EmailClient emailClient =
                new EmailClient();

        NotificationService email =
                new EmailAdapter(emailClient);

        NotificationManager emailManager =
                new NotificationManager(email);

        emailManager.sendNotification(
                "user@gmail.com",
                "Salom! Bu Email xabar."
        );
    }
}