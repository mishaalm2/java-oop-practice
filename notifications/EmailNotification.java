public class EmailNotification extends Notification {
    private String emailAddress;

    public EmailNotification(String message, String emailAddress) {
        super(message);
        this.emailAddress = emailAddress;
    }
    @Override
    public String send() {
        return "Sending EMAIL to " + emailAddress + ": " + message;
    }
}
