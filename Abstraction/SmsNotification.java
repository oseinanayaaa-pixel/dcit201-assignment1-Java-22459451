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
    public String getType() {
        return getChannel();
    }

    @Override
    public boolean isValid() {
        return isValidRecipient();
    }

    public boolean isValidRecipient() {
        // a 0 followed by 9 more digits
        return isValidRecipient().matches("0[0-9]{9}");
    }

    @Override
    public double getCost() {
        // Math.ceil rounds up, so part of 160 counts as a full one
        return Math.ceil(getMessage().length() / 160.0) * 0.05;
    }

    private String getMessage() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'getMessage'");
    }

    @Override
    public String schedule(String dateTime) {
        return "SMS to " + isValidRecipient() + " scheduled for " + dateTime;
    }
}

