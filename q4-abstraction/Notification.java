/*
 * Name: Anass Abdallah
 * Student ID: 22486389
 * Question: 4
 */


public abstract class Notification {
    private final String recipient;
    private final String message;

    public Notification(String recipient, String message) {
        this.recipient = recipient;
        this.message = message;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getMessage() {
        return message;
    }

    public abstract String getChannel();

    public abstract boolean isValidRecipient();
    public abstract double getCost();

    public final String send() {
        if (!isValidRecipient()) {
            return "Sorry! Failed to send notification: Invalid recipient.";
        }
   

    String preview = getMessage();
    if (preview.length() > 30) {
        preview = preview.substring(0, 30) + "...";
    }

    return getChannel() + " to " + getRecipient() + ": " + preview + " (Cost: GHS " + String.format("%.2f", getCost()) + ")";
   
}
}