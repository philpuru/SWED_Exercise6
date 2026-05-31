/**
 * A data model representing a user's monitoring subscription.
 * It links a specific website node to the user's preferred settings,
 * such as the check interval and the preferred alert method.
 */

public class Subscription {
    private String monitorSetupId;
    private String checkIntervalHours;
    private String alertMethodPreferred;
    private boolean isMonitorActive;
    private Website monitoredSiteNode;

    public Subscription(String monitorSetupId, Website monitoredSiteNode) {
        this.monitorSetupId = monitorSetupId;
        this.monitoredSiteNode = monitoredSiteNode;
        this.isMonitorActive = true;
    }

    public void updatePreferences(String newInterval, String newAlertMethod) {
        this.checkIntervalHours = newInterval;
        this.alertMethodPreferred = newAlertMethod;
    }

    public String getAlertMethodPreferred() {
        return this.alertMethodPreferred;
    }

    public Website getMonitoredSiteNode() {
        return this.monitoredSiteNode;
    }
}