// Name: Nana Yaa Agyeiwaa Osei
// Student ID: 22459451
// Question 4: Abstraction

public class SmsNotification extends Notification implements Schedulable {
    public SmsNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "SMS";
    }

    @Override
    public boolean isValidRecipient() {
        // a 0 followed by exactly 9 more digits
        return getRecipient().matches("0[0-9]{9}");
    }

    @Override
    public double getCost() {
        // round up: 161 characters counts as 2 parts
        int parts = (getMessage().length() + 159) / 160;
        return parts * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        return "Scheduled SMS to " + getRecipient() + " for " + dateTime;
    }
}
