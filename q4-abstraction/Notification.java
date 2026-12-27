/*

Name: Banini Augustine Mawuli Davordzie
Student Id: 22439290
Question 4

*/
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

    public final String send() {
        if (!this.isValidRecipient()) {
            return "Failed to send: Invalid recipient (" + this.recipient + ")";
        }

        String preview = this.message;
        if (this.message != null && this.message.length() > 30) {
            preview = this.message.substring(0, 30) + "...";
        }

        return "Channel: " + this.getChannel() + " | Recipient: " + this.recipient + " | Message: " + preview + " | Cost: " + String.format("%.2f", this.getCost());
    }

    @Override
    public String toString() {
        return "Channel: " + this.getChannel()  + " | Recipient: " + this.recipient  + " | Message: " + this.message  + " | Cost: " + String.format("%.2f", this.getCost());
    }
}
