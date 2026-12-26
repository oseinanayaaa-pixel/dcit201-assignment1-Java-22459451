// Name: Nana Yaa Agyeiwaa Osei
// Student ID: 22459451
// Question 4: Abstraction

public class PushNotification extends Notification {
    private final String recipient;

    public PushNotification(String recipient, String message) {
        super(recipient, message);
        this.recipient = recipient;
    }

    @Override
    public String getType() {
        return "Push";
    }

    @Override
    public boolean isValid() {
        return isValidRecipient();
    }

    public String getChannel() {
        return "Push";
    }

    public boolean isValidRecipient() {
        return recipient.startsWith("tok_") && recipient.length() >= 12;
    }

    @Override
    public double getCost() {
        return 0;
    }
}
