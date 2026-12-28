/*
 * Name: Anass Abdallah
 * Student ID: 22486389
 * Question: 4
 */



public class PushNotification extends Notification {
    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }
    public String getChannel() {
        return "Push";
    }

    public boolean isValidRecipient() {
        String token = getRecipient();
        return token.startsWith("tok_") && token.length() >= 12;
    }
    public double getCost() {
        return 0.0; 
    }
   
}