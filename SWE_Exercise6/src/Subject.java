
/**
 * The Subject interface is part of the Observer pattern.
 * Any class implementing this interface (in this case, the Website) acts as a "message sender."
 * It defines methods for observers to register (attach) and unregister (detach),
 * as well as a method to notify all observers (notifyObservers).
 */

public interface Subject {
    void attach(Observer observer);
    void detach(Observer observer);
    void notifyObservers();
}
