/**
 * A service class responsible for executing outbound notifications.
 * It encapsulates a specific CommunicationChannel strategy and delegates
 * the actual message dispatching to it.
 */

public class NotificationService {
    private CommunicationChannel deliveryMechanism;

    public NotificationService(CommunicationChannel deliveryMechanism) {
        this.deliveryMechanism = deliveryMechanism;
    }

    public void triggerUpdateAlert(User targetUser, String alertText) {
        deliveryMechanism.dispatchMessage(
                targetUser.getPrimaryContactEmail(),
                alertText);
    }
}
