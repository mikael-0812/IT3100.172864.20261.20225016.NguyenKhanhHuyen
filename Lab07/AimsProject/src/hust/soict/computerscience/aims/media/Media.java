package hust.soict.computerscience.aims.media;

import java.util.Comparator;
import java.util.Objects;

public abstract class Media implements Comparable<Media> {
    public static final Comparator<Media> COMPARE_BY_TITLE_COST =
            new MediaComparatorByTitleCost();
    public static final Comparator<Media> COMPARE_BY_COST_TITLE =
            new MediaComparatorByCostTitle();

    private static int nbMedia = 0;

    private final int id;
    private String title;
    private String category;
    private final float cost;

    public Media(String title) {
        this(title, null, 0);
    }

    public Media(String title, String category, float cost) {
        if (!Float.isFinite(cost) || cost < 0) {
            throw new IllegalArgumentException("Cost must be finite and non-negative.");
        }
        this.title = requireTitle(title);
        this.category = category;
        this.cost = cost;
        this.id = ++nbMedia;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }

    public float getCost() {
        return cost;
    }

    public void setTitle(String title) {
        this.title = requireTitle(title);
    }

    static String requireTitle(String title) {
        if (title == null || title.isBlank()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        return title.strip();
    }

    public static int getNbMedia() {
        return nbMedia;
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Media)) {
            return false;
        }
        Media media = (Media) object;
        return title.equals(media.title) && Float.compare(cost, media.cost) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, cost);
    }

    @Override
    public int compareTo(Media other) {
        int byTitle = title.compareTo(other.title);
        return byTitle != 0 ? byTitle : Float.compare(other.cost, cost);
    }

    @Override
    public abstract String toString();
}
