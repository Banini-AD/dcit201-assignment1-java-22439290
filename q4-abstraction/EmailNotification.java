/*

Name: Banini Augustine Mawuli Davordzie
Student Id: 22439290
Question 4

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
        String recipient = this.getRecipient();
        if (recipient == null) {
            return false;
        }
        int atIndex = recipient.indexOf('@');
        int dotIndex = recipient.indexOf('.', atIndex + 1);
        return atIndex > 0 && dotIndex > atIndex + 1 && dotIndex < recipient.length() - 1;
    }

    @Override
    public double getCost() {
        return 0.0;
    }

    @Override
    public String schedule(String dateTime) {
        if (!this.isValidRecipient()) {
            return "Failed to schedule: Invalid recipient (" + this.getRecipient() + ")";
        }
        return "Scheduled " + this.getChannel() + " | Recipient: " + this.getRecipient() + " | DateTime: " + dateTime;
    }
}
