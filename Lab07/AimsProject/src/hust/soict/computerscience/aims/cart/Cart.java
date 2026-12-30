package hust.soict.computerscience.aims.cart;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import hust.soict.computerscience.aims.media.Media;

public class Cart {
    public static final int MAX_NUMBERS_ORDERED = 20;

    private final ObservableList<Media> itemsOrdered = FXCollections.observableArrayList();
    private final ObservableList<Media> itemsView = FXCollections.unmodifiableObservableList(itemsOrdered);

    public boolean addMedia(Media media) {
        if (media == null) {
            System.out.println("The media is invalid.");
            return false;
        }
        if (itemsOrdered.size() >= MAX_NUMBERS_ORDERED) {
            System.out.println("The cart is full.");
            return false;
        }
        if (itemsOrdered.contains(media)) {
            System.out.println("The media is already in the cart.");
            return false;
        }
        itemsOrdered.add(media);
        System.out.println("The media has been added to the cart.");
        if (itemsOrdered.size() == MAX_NUMBERS_ORDERED - 1) {
            System.out.println("The cart is almost full.");
        }
        return true;
    }

    public boolean removeMedia(Media media) {
        if (!itemsOrdered.remove(media)) {
            System.out.println("The media was not found in the cart.");
            return false;
        }
        System.out.println("The media has been removed from the cart.");
        return true;
    }

    public float totalCost() {
        float total = 0;
        for (Media media : itemsOrdered) {
            total += media.getCost();
        }
        return total;
    }

    public void printCart() {
        System.out.println("***********************CART***********************");
        System.out.println("Ordered Items:");
        if (itemsOrdered.isEmpty()) {
            System.out.println("The cart is empty.");
        } else {
            for (int i = 0; i < itemsOrdered.size(); i++) {
                System.out.println((i + 1) + ". " + itemsOrdered.get(i));
            }
        }
        System.out.printf("Total cost: %.2f $%n", totalCost());
        System.out.println("**************************************************");
    }

    public Media findById(int id) {
        for (Media media : itemsOrdered) {
            if (media.getId() == id) {
                return media;
            }
        }
        return null;
    }

    public List<Media> findByTitle(String title) {
        List<Media> matches = new ArrayList<>();
        if (title == null) {
            return matches;
        }
        String normalizedTitle = title.trim().toLowerCase();
        for (Media media : itemsOrdered) {
            if (media.getTitle().toLowerCase().contains(normalizedTitle)) {
                matches.add(media);
            }
        }
        return matches;
    }

    public void searchById(int id) {
        Media match = findById(id);
        if (match == null) {
            System.out.println("No media with ID " + id + " was found.");
        } else {
            System.out.println(match);
        }
    }

    public void searchByTitle(String title) {
        List<Media> matches = findByTitle(title);
        if (matches.isEmpty()) {
            System.out.println("No media matching \"" + title + "\" was found.");
            return;
        }
        for (Media media : matches) {
            System.out.println(media);
        }
    }

    public void sortByTitleCost() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_TITLE_COST);
    }

    public void sortByCostTitle() {
        Collections.sort(itemsOrdered, Media.COMPARE_BY_COST_TITLE);
    }

    public ObservableList<Media> getItemsOrdered() {
        return itemsView;
    }

    public int size() {
        return itemsOrdered.size();
    }

    public boolean isEmpty() {
        return itemsOrdered.isEmpty();
    }

    public void clear() {
        itemsOrdered.clear();
    }
}
