package hust.soict.computerscience.aims.store;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import hust.soict.computerscience.aims.media.Media;

public class Store {
    public static final int MAX_NUMBERS_STORED = 100;

    private final ArrayList<Media> itemsInStore = new ArrayList<>();

    public boolean addMedia(Media media) {
        if (media == null) {
            System.out.println("The media is invalid.");
            return false;
        }
        if (itemsInStore.size() >= MAX_NUMBERS_STORED) {
            System.out.println("The store is full.");
            return false;
        }
        if (itemsInStore.contains(media)) {
            System.out.println("The media is already in the store.");
            return false;
        }
        itemsInStore.add(media);
        System.out.println("The media has been added to the store.");
        return true;
    }

    public boolean removeMedia(Media media) {
        if (!itemsInStore.remove(media)) {
            System.out.println("The media was not found in the store.");
            return false;
        }
        System.out.println("The media has been removed from the store.");
        return true;
    }

    public Media findByTitle(String title) {
        if (title == null) {
            return null;
        }
        for (Media media : itemsInStore) {
            if (media.getTitle().equalsIgnoreCase(title.trim())) {
                return media;
            }
        }
        return null;
    }

    public Media findById(int id) {
        for (Media media : itemsInStore) {
            if (media.getId() == id) {
                return media;
            }
        }
        return null;
    }

    public List<Media> searchByTitle(String title) {
        List<Media> matches = new ArrayList<>();
        if (title == null) {
            return matches;
        }
        String normalizedTitle = title.trim().toLowerCase();
        for (Media media : itemsInStore) {
            if (media.getTitle().toLowerCase().contains(normalizedTitle)) {
                matches.add(media);
            }
        }
        return matches;
    }

    public List<Media> getItemsInStore() {
        return Collections.unmodifiableList(itemsInStore);
    }

    public int size() {
        return itemsInStore.size();
    }

    public boolean isEmpty() {
        return itemsInStore.isEmpty();
    }

    public void printStore() {
        System.out.println("***********************STORE**********************");
        if (itemsInStore.isEmpty()) {
            System.out.println("The store is empty.");
        } else {
            for (int i = 0; i < itemsInStore.size(); i++) {
                System.out.println((i + 1) + ". " + itemsInStore.get(i));
            }
        }
        System.out.println("**************************************************");
    }
}
