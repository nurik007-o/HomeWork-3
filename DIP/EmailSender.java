package DIP;

public class EmailSender implements Notifier {
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}
