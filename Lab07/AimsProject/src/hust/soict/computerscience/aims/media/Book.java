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

    public boolean addAuthor(String authorName) {
        if (authorName == null || authorName.isBlank() || authors.contains(authorName.strip())) {
            return false;
        }
        return authors.add(authorName.strip());
    }

    public boolean removeAuthor(String authorName) {
        return authorName != null && authors.remove(authorName.strip());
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
