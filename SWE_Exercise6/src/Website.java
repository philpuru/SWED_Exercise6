import java.util.ArrayList;
import java.util.List;

/**
 * Represents a website whose content is being monitored.
 * Acts as the Context in the Strategy Pattern and the Subject in the Observer Pattern.
 *
 */
public class Website implements Subject {
    private String targetSiteUrl;
    private String previousContent;
    private String currentContent;
    private ComparisonStrategy comparisonStrategy;
    private List<Observer> observers;
    /**
     * Creates a new Website monitor with an initial content.
     *
     * @param targetSiteUrl the URL of the website to monitor
     * @param initialContent the baseline content for future comparisons
     */

    public Website(String targetSiteUrl, String initialContent) {
        this.targetSiteUrl = targetSiteUrl;
        this.previousContent = initialContent;
        this.currentContent = initialContent;
        this.comparisonStrategy = new HtmlContentStrategy();
        this.observers = new ArrayList<>();
    }
    /**
     * Sets the algorithm used to compare website content.
     *
     * @param comparisonStrategy the specific comparison strategy to apply
     */

    public void setComparisonStrategy(ComparisonStrategy comparisonStrategy) {
        this.comparisonStrategy = comparisonStrategy;
    }


    public void setCurrentContent(String currentContent) {
        this.currentContent = currentContent;
    }

    @Override
    public void attach(Observer observer) {
        observers.add(observer);
    }

    @Override
    public void detach(Observer observer) {
        observers.remove(observer);
    }

    @Override
    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update("Website updated: " + targetSiteUrl);
        }
    }
    /**
     * Checks if the website content has changed based on the configured strategy.
     *
     * @return true if the content has changed, false otherwise
     */
    public boolean hasContentChangedRecently() {
        return comparisonStrategy.hasChanged(previousContent, currentContent);
    }

    public void checkAndNotify() {
        if (hasContentChangedRecently()) {
            previousContent = currentContent;
            notifyObservers();
        }
    }
}
