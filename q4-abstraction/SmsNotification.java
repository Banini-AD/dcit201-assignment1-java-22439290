/*

Name: Banini Augustine Mawuli Davordzie
Student Id: 22439290
Question 4

*/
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
        String recipient = this.getRecipient();
        return recipient != null && recipient.matches("0\\d{9}");
    }

    @Override
    public double getCost() {
        String message = this.getMessage();
        if (message == null || message.isEmpty()) {
            return 0.0;
        }
        int segments = (int) Math.ceil(message.length() / 160.0);
        return segments * 0.05;
    }

    @Override
    public String schedule(String dateTime) {
        if (!this.isValidRecipient()) {
            return "Invalid recipient (" + this.getRecipient() + ")";
        }
        return "Scheduled " + this.getChannel() + " | Recipient: " + this.getRecipient()  + " | DateTime: " + dateTime;
    }
}
