package hust.soict.computerscience.test.media;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;
import javafx.collections.transformation.FilteredList;
import hust.soict.computerscience.aims.Aims;
import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.*;
import hust.soict.computerscience.aims.screen.customer.CustomerApplication;
import hust.soict.computerscience.aims.store.Store;

public class Lab07Test {
    private static void invalid(Runnable action) {
        try {
            action.run();
            throw new AssertionError("Expected invalid input");
        } catch (IllegalArgumentException expected) {
            assert !expected.getMessage().isBlank();
        }
    }

    public static void main(String[] args) {
        for (float value : new float[]{-1, Float.NaN, Float.POSITIVE_INFINITY, Float.NEGATIVE_INFINITY}) {
            invalid(() -> new Book("Test", "Book", value));
        }
        invalid(() -> new Book(null));
        invalid(() -> new Track(" ", 1));
        Book book = new Book("Shared", "Book", 5);
        invalid(() -> book.setTitle(" "));
        assert book.addAuthor("A");
        assert !book.addAuthor(" A ") && !book.addAuthor(null);
        assert book.removeAuthor("A") && !book.removeAuthor("A");
        CompactDisc cd = new CompactDisc("Album", "Music", "Director", "Artist", 5);
        assert !cd.addTrack(null) && !cd.removeTrack(null);
        Media equal = new DigitalVideoDisc("Shared", "Film", 5);
        Media expensive = new DigitalVideoDisc("Shared", "Film", 10);
        assert book.equals(equal) && equal.equals(book);
        assert book.hashCode() == equal.hashCode() && book.compareTo(equal) == 0;
        assert !book.equals(null) && !book.equals("Shared") && !book.equals(expensive);
        assert expensive.compareTo(book) < 0 && cd.compareTo(book) < 0;
        assert Media.COMPARE_BY_TITLE_COST.compare(expensive, book) < 0;
        assert Media.COMPARE_BY_COST_TITLE.compare(cd, book) < 0;

        Store store = new Store();
        Cart cart = new Cart();
        assert !store.addMedia(null) && !cart.addMedia(null);
        assert store.addMedia(book) && !store.addMedia(equal) && store.addMedia(expensive);
        assert store.searchByTitle("shared").size() == 2;
        assert store.removeMedia(equal) && !store.removeMedia(equal);
        assert store.findById(expensive.getId()) == expensive;
        assert cart.addMedia(book) && !cart.addMedia(equal) && cart.addMedia(expensive);
        assert cart.addMedia(cd);
        FilteredList<Media> matches = new FilteredList<>(cart.getItemsOrdered(),
                item -> item.getTitle().equals("Shared"));
        cart.sortByTitleCost();
        assert cart.getItemsOrdered().equals(List.of(cd, expensive, book));
        cart.sortByCostTitle();
        assert cart.getItemsOrdered().equals(List.of(expensive, cd, book));
        assert matches.size() == 2 && cart.totalCost() == 20;
        assert cart.removeMedia(equal) && !cart.removeMedia(equal);
        assert matches.size() == 1 && matches.getFirst() == expensive;
        cart.clear();
        assert matches.isEmpty();
        store.addMedia(book);
        String commands = "1\n2\nShared\n" + expensive.getId() + "\n3\nShared\n"
                + expensive.getId() + "\n0\n0\n";
        new Aims(store, cart, new Scanner(commands)).run();
        assert cart.size() == 1 && cart.findById(expensive.getId()) == expensive;
        new Aims(store, cart, new Scanner("2\n1\n1\nPartial\nBook\nNaN\n")).run();
        assert store.findByTitle("Partial") == null;
        try {
            CustomerApplication.loadView("Missing", null);
            throw new AssertionError("Missing FXML must fail");
        } catch (IOException expected) {
            assert expected.getMessage().contains("Missing.fxml");
        }
        System.out.println("Lab07Test passed.");
    }
}
