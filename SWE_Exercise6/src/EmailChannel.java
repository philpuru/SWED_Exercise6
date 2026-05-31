/**
 * A concrete communication strategy for dispatching alerts via Email.
 */

public class EmailChannel implements CommunicationChannel {
    @Override
    public void dispatchMessage(String recipientDestination, String alertPayload) {
        System.out.println("Emailing " + recipientDestination + ": " + alertPayload);
    }
}
