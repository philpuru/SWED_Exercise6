/**
 * Represents a registered user of the monitoring system.
 * Acts as a Concrete Observer in the Observer Pattern. It receives update
 * notifications from the monitored websites and immediately delegates the
 * alerting process to the NotificationService.
 */

import java.util.ArrayList;
import java.util.List;

public class User implements Observer {
    private String studentUserId;
    private String primaryContactEmail;
    private List<Subscription> activeUserSubs;
    private NotificationService notificationService;

    public User(String studentUserId, String primaryContactEmail, NotificationService notificationService) {
        this.studentUserId = studentUserId;
        this.primaryContactEmail = primaryContactEmail;
        this.notificationService = notificationService;
        this.activeUserSubs = new ArrayList<>();
    }



    @Override
    public void update(String alertMessage) {
        notificationService.triggerUpdateAlert(this, alertMessage);
    }

    public String getPrimaryContactEmail() {
        return this.primaryContactEmail;
    }
}
