package hust.soict.computerscience.aims.media;

import java.util.Comparator;

public class MediaComparatorByCostTitle implements Comparator<Media> {
    @Override
    public int compare(Media first, Media second) {
        int costComparison = Float.compare(second.getCost(), first.getCost());
        if (costComparison != 0) {
            return costComparison;
        }
        return first.getTitle().compareToIgnoreCase(second.getTitle());
    }
}
