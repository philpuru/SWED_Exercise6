/**
 * The Strategy interface for website content comparison.
 * It defines the contract that all concrete comparison strategies must follow
 * to evaluate whether the website content has changed.
 */

public interface ComparisonStrategy {
    boolean hasChanged(String previousContent, String currentContent);
}
