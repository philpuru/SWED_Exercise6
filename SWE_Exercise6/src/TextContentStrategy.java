/**
 * A concrete strategy for comparing website content.
 * This strategy uses a regular expression to strip all HTML tags from the content
 * and then compares only the remaining plain, visible text.
 */

public class TextContentStrategy implements ComparisonStrategy {
    @Override
    public boolean hasChanged(String previousContent, String currentContent) {
        String previousText = stripHtml(previousContent);
        String currentText = stripHtml(currentContent);
        return !previousText.equals(currentText);
    }

    private String stripHtml(String html) {
        return html.replaceAll("<[^>]*>", "").trim();
    }
}
