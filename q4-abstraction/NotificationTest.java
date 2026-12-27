/*

Name: Banini Augustine Mawuli Davordzie
Student Id: 22439290
Question 4

*/
public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Your mobile money transfer was successful."));

        String longSmsMessage = "Dear valued customer, your monthly account statement is now ready for review. "
                + "Please log in to the mobile app or visit any branch in Accra for further assistance with your account.";
        service.add(new SmsNotification("0509876543", longSmsMessage));

        service.add(new EmailNotification("kwame.mensah@example.com", "Welcome to our platform! Verify your email to get started."));

        service.add(new PushNotification("tok_9876543210ab", "New login detected on your device."));

        service.add(new SmsNotification("12345", "This message has an invalid phone number."));

        double totalCost = service.sendAll();
        System.out.println("\nTotal Cost: GHS " + String.format("%.2f", totalCost) + "\n");

        service.scheduleAll("2026-12-28 09:00");
    }
}
