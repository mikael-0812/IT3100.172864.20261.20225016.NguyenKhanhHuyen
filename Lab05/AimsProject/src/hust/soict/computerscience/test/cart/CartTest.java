
package hust.soict.computerscience.test.cart;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;

public class CartTest {
    public static void main(String[] args) {
        Cart cart = new Cart();

        DigitalVideoDisc dvd1 = new DigitalVideoDisc(
                "The Lion King", "Animation",
                "Roger Allers", 87, 19.95f);

        DigitalVideoDisc dvd2 = new DigitalVideoDisc(
                "Star Wars", "Science Fiction", 24.95f);

        DigitalVideoDisc dvd3 = new DigitalVideoDisc(
                "Aladin", "Animation", 18.99f);

        assert cart.addMedia(dvd1);
        assert cart.addMedia(dvd2);
        assert cart.addMedia(dvd3);
        assert cart.size() == 3;
        assert cart.findById(dvd1.getId()) == dvd1;
        assert cart.findByTitle("Aladin").contains(dvd3);

        cart.printCart();

        assert cart.removeMedia(dvd2);
        assert cart.size() == 2;

        cart.printCart();
        System.out.println("CartTest passed.");
    }
}
