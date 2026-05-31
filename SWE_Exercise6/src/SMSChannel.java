/**
 * A concrete communication strategy for dispatching alerts via SMS text messages.
 */

public class SMSChannel implements CommunicationChannel {
    @Override
    public void dispatchMessage(String recipientDestination, String alertPayload) {
        System.out.println("Texting " + recipientDestination + ": " + alertPayload);
    }
}