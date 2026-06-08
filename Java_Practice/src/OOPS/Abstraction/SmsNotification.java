package OOPS.Abstraction;

public class SmsNotification extends Notification {

    private String phoneNumber;

    public SmsNotification(String message, String phoneNumber) {
        super(message);
        this.phoneNumber = phoneNumber;
    }

    @Override
    public void send() {
        System.out.println("Sending SMS to " + phoneNumber + ": " + getMessage());
    }
}
