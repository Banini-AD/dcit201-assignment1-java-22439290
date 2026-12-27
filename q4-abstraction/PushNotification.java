/*

Name: Banini Augustine Mawuli Davordzie
Student Id: 22439290
Question 4

*/
public class PushNotification extends Notification {

    public PushNotification(String recipient, String message) {
        super(recipient, message);
    }

    @Override
    public String getChannel() {
        return "Push";
    }

    @Override
    public boolean isValidRecipient() {
        String recipient = this.getRecipient();
        return recipient != null && recipient.startsWith("tok_") && recipient.length() >= 12;
    }

    @Override
    public double getCost() {
        return 0;
    }
}
