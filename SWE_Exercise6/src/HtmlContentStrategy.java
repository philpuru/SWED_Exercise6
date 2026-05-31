/**
 * A concrete strategy for comparing website content.
 * This strategy performs a strict exact-match comparison on the raw HTML strings.
 * It triggers a change even if only a single HTML tag is modified.
 */

public class HtmlContentStrategy implements ComparisonStrategy {
    @Override
    public boolean hasChanged(String previousContent, String currentContent) {
        return !previousContent.equals(currentContent);
    }
}
