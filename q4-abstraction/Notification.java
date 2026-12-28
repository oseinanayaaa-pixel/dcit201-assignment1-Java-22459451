// Name: Nana Yaa Agyeiwaa Osei
// Student ID: 22459451
// Question 4: Abstraction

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

    // final: every channel must follow the same sending steps
    public final String send() {
        if (!isValidRecipient()) {
            return "FAILED: invalid " + getChannel() + " recipient: " + recipient;
        }
        String preview = message;
        if (message.length() > 30) {
            preview = message.substring(0, 30) + "...";
        }
        return getChannel() + " to " + recipient + ": " + preview
                + " (cost GHS " + String.format("%.2f", getCost()) + ")";
    }
}

