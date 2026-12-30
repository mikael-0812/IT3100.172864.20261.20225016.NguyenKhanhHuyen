package hust.soict.computerscience.test.store;

import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.store.Store;

public class StoreTest {
    public static void main(String[] args) {
        Store store = new Store();
        DigitalVideoDisc dvd = new DigitalVideoDisc(
                "The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        Book book = new Book("Clean Code", "Programming", 30.00f);
        CompactDisc cd = new CompactDisc(
                "Greatest Hits", "Music", "A Director", "An Artist", 25.00f);

        assert store.addMedia(dvd);
        assert store.addMedia(book);
        assert store.addMedia(cd);
        assert !store.addMedia(new Book("Clean Code", "Duplicate", 30.00f));
        assert store.size() == 3;
        assert store.findByTitle("clean code") == book;
        assert store.findById(dvd.getId()) == dvd;
        assert store.searchByTitle("great").contains(cd);
        assert store.searchByTitle("missing").isEmpty();
        assert store.removeMedia(book);
        assert !store.removeMedia(book);
        assert store.size() == 2;

        store.printStore();
        System.out.println("StoreTest passed.");
    }
}
