package hust.soict.computerscience.test.cart;

import java.util.List;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Track;

public class CartTest {
    public static void main(String[] args) {
        Cart cart = new Cart();
        DigitalVideoDisc dvd = new DigitalVideoDisc(
                "The Lion King", "Animation", "Roger Allers", 87, 19.95f);
        Book book = new Book("Clean Code", "Programming", 30.00f);
        CompactDisc cd = new CompactDisc(
                "Acoustic Collection", "Music", "A Director", "An Artist", 15.50f);
        cd.addTrack(new Track("First Track", 4));

        assert cart.addMedia(dvd);
        assert cart.addMedia(book);
        assert cart.addMedia(cd);
        assert !cart.addMedia(new Book("Clean Code", "Other", 30.00f));
        assert cart.size() == 3;
        assert Math.abs(cart.totalCost() - 65.45f) < 0.001f;
        assert cart.findById(dvd.getId()) == dvd;
        assert cart.findById(-1) == null;
        assert cart.findByTitle("code").contains(book);
        assert cart.findByTitle("missing").isEmpty();

        cart.sortByTitleCost();
        List<Media> titleSorted = cart.getItemsOrdered();
        assert titleSorted.get(0) == cd;
        assert titleSorted.get(1) == book;
        assert titleSorted.get(2) == dvd;

        cart.sortByCostTitle();
        List<Media> costSorted = cart.getItemsOrdered();
        assert costSorted.get(0) == book;
        assert costSorted.get(1) == dvd;
        assert costSorted.get(2) == cd;

        assert cart.removeMedia(book);
        assert !cart.removeMedia(book);
        cart.searchById(-1);
        cart.searchByTitle("missing");
        cart.printCart();
        cart.clear();
        assert cart.isEmpty();

        Cart fullCart = new Cart();
        for (int i = 0; i < Cart.MAX_NUMBERS_ORDERED; i++) {
            assert fullCart.addMedia(new Book("Book " + i, "Test", i));
        }
        assert !fullCart.addMedia(new Book("One Too Many", "Test", 1));
        assert fullCart.size() == Cart.MAX_NUMBERS_ORDERED;

        System.out.println("CartTest passed.");
    }
}
