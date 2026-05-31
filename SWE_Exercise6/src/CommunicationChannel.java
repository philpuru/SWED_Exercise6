/**
 * The Strategy interface for message delivery mechanisms.
 * It defines the operation for dispatching alerts, allowing the system to flexibly
 * switch between different communication methods (e.g., Email, SMS) at runtime.
 */

public interface CommunicationChannel {
    void dispatchMessage(String recipientDestination, String alertPayload);
}
