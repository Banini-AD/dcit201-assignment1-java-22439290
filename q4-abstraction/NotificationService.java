/*

Name: Banini Augustine Mawuli Davordzie
Student Id: 22439290
Question 4

*/
import java.util.ArrayList;
import java.util.List;

public class NotificationService {
    private final List<Notification> notifications;

    public NotificationService() {
        this.notifications = new ArrayList<>();
    }

    public void add(Notification notification) {
        if (notification != null) {
            this.notifications.add(notification);
        }
    }

    public double sendAll() {
        double totalCost = 0.0;
        for (Notification notification : this.notifications) {
            System.out.println(notification.send());
            if (notification.isValidRecipient()) {
                totalCost += notification.getCost();
            }
        }
        return totalCost;
    }

    public void scheduleAll(String dateTime) {
        for (Notification notification : this.notifications) {
            if (notification.isValidRecipient() && notification instanceof Schedulable) {
                Schedulable schedulable = (Schedulable) notification;
                System.out.println(schedulable.schedule(dateTime));
            }
        }
    }
}
