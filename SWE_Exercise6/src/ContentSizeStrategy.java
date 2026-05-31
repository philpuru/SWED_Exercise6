/**
 * A concrete strategy for comparing website content.
 * This strategy evaluates changes by simply comparing the string length
 * (number of characters) of the previous and current content.
 */

public class ContentSizeStrategy implements ComparisonStrategy {
    /**
     * Compares the previous and current content to determine if a change occurred.
     *
     * @param previousContent the content from the last check
     * @param currentContent the newly fetched content
     * @return true if the content has changed according to the specific strategy, false otherwise
     */
    @Override
    public boolean hasChanged(String previousContent, String currentContent) {
        return previousContent.length() != currentContent.length();
    }
}
