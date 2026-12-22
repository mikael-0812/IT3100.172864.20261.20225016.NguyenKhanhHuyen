package hust.soict.computerscience.aims.media;

import java.util.Comparator;

public class MediaComparatorByTitleCost implements Comparator<Media> {
    @Override
    public int compare(Media first, Media second) {
        int titleComparison = first.getTitle().compareToIgnoreCase(second.getTitle());
        if (titleComparison != 0) {
            return titleComparison;
        }
        return Float.compare(second.getCost(), first.getCost());
    }
}
