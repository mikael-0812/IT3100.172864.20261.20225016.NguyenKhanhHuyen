
package hust.soict.computerscience.aims.media;

import java.util.ArrayList;
import java.util.List;

public class Book extends Media {
    private final ArrayList<String> authors = new ArrayList<>();
    private String content = "";

    public Book(String title) {
        super(title);
    }

    public Book(String title, String category, float cost) {
        super(title, category, cost);
    }

    public List<String> getAuthors() {
        return new ArrayList<>(authors);
    }

    public void addAuthor(String authorName) {
        if (authorName != null && !authorName.isBlank()) {
            String normalizedName = authorName.trim();
            if (!authors.contains(normalizedName)) {
                authors.add(normalizedName);
            }
        }
    }

    public void removeAuthor(String authorName) {
        if (authors.contains(authorName)) {
            authors.remove(authorName);
        }
    }

    public String getContent() {
        return content;
    }

    public void setContent(String content) {
        this.content = content == null ? "" : content;
    }

    public int getContentLength() {
        String normalizedContent = content.trim();
        if (normalizedContent.isEmpty()) {
            return 0;
        }
        return normalizedContent.split("\\s+").length;
    }

    @Override
    public String toString() {
        return "Book - " + getTitle()
                + " - " + getCategory()
                + " - Authors: " + authors
                + " - Content length: " + getContentLength()
                + ": " + String.format("%.2f", getCost()) + " $";
    }
}
