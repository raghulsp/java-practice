package OOPS.Abstraction;

public class EmailNotification extends Notification {

    private String toEmail;

    public EmailNotification(String message, String toEmail) {
        super(message);
        this.toEmail = toEmail;
    }

    @Override
    public void send() {
        System.out.println("Sending EMAIL to " + toEmail + ": " + getMessage());
    }
}
