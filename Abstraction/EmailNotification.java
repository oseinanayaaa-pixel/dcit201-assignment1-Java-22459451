// Name: Nana Yaa Agyeiwaa Osei
// Student ID: 22459451
// Question 4: Abstraction

public class EmailNotification extends Notification implements Schedulable {
    private final String recipient;

    public EmailNotification(String recipient, String message) {
        super(recipient, message);
        this.recipient = recipient;
    }

    public String getRecipient() {
        return recipient;
    }

    public String getChannel() {
        return "Email";
    }

    public boolean isValidRecipient() {
        int at = getRecipient().indexOf('@');
        // there must be an @, and a . somewhere after it
        return at >= 0 && getRecipient().indexOf('.', at) > at;
    }

    @Override
    public double getCost() {
        return 0;
    }

    @Override
    public String schedule(String dateTime) {
        return "Email to " + getRecipient() + " scheduled for " + dateTime;
    }
}

abstract class Notification {
    private final String recipient;
    private final String message;

    protected Notification(String recipient, String message) {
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

    public abstract double getCost();
}

interface Schedulable {
    String schedule(String dateTime);
}

