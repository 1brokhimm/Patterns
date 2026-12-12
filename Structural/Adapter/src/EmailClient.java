public class EmailClient {

    public void sendEmail(String emailAddress,
                          String subject,
                          String body) {

        System.out.println("Email yuborildi!");
        System.out.println("Email: " + emailAddress);
        System.out.println("Mavzu: " + subject);
        System.out.println("Xabar: " + body);
    }
}