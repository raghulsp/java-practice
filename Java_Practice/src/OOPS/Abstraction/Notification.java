package OOPS.Abstraction;

public abstract class Notification {

    private String message;

    public Notification(String message) { this.message = message; }

    public abstract void send();

    protected String getMessage() { return message; }
}
