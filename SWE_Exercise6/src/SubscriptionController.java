
import java.util.ArrayList;
import java.util.List;
/**
 * Manages user subscriptions and the lifecycle of website monitors.
 */
public class SubscriptionController {
    private List<User> registeredAccounts;
    private List<Subscription> systemMonitors;
    private NotificationService outboundAlerter;

    public SubscriptionController(NotificationService outboundAlerter) {
        this.outboundAlerter = outboundAlerter;
        this.registeredAccounts = new ArrayList<>();
        this.systemMonitors = new ArrayList<>();
    }
    /**
     * Sets up a new monitoring subscription for a user and applies the requested comparison strategy.
     *
     * @param accountInfo the user requesting the monitor
     * @param siteUrl the URL of the website to monitor
     * @param interval the frequency of checks
     * @param method the strategy identifier ("size", "text", or defaults to html)
     */
    public void setupNewSiteMonitor(User accountInfo, String siteUrl, String interval, String method) {
        Website newTarget = new Website(siteUrl, "initialHash123");
        if (method.equals("size")) {
            newTarget.setComparisonStrategy(new ContentSizeStrategy());
        } else if (method.equals("text")) {
            newTarget.setComparisonStrategy(new TextContentStrategy());
        } else {
            newTarget.setComparisonStrategy(new HtmlContentStrategy());
        }

        Subscription newMonitor = new Subscription("mon-" + System.currentTimeMillis(), newTarget);
        newMonitor.updatePreferences(interval, method);
        systemMonitors.add(newMonitor);

    }

    public void processAllActiveMonitors() {
        for (Subscription currentMonitor : systemMonitors) {
            if (currentMonitor.getMonitoredSiteNode().hasContentChangedRecently()) {
                User dummyAccount = new User("u1", "test@student.com",  this.outboundAlerter);
                outboundAlerter.triggerUpdateAlert(dummyAccount, "Website Updated!");
            }
        }
    }
}