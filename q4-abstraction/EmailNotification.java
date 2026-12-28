/*
 * Name: Anass Abdallah
 * Student ID: 22486389
 * Question: 4
 */



public class EmailNotification extends Notification implements Schedulable {
    public EmailNotification(String recipient, String message) {
        super(recipient, message);
    }
    @Override
    public String getChannel() {
        return "Email";
    }


    @Override
    public boolean isValidRecipient() {
        String address = getRecipient();
        int at = address.indexOf('@');
        int dot = address.indexOf('.', at);
        return at > 0 && dot > at;
    }

    @Override
public double getCost() {
        return 0.0; 
    }

    @Override
    public String schedule(String dateTime) {
        return "Email Notification to " + getRecipient() + " scheduled for " + dateTime + ": " + getMessage();
    }

   
}