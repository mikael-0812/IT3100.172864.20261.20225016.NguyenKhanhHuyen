package hust.soict.computerscience.test.screen.customer.store;

import java.io.IOException;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import hust.soict.computerscience.aims.Aims;
import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.screen.customer.CustomerApplication;
import hust.soict.computerscience.aims.screen.customer.controller.ViewStoreController;
import hust.soict.computerscience.aims.store.Store;

public class TestViewStoreScreen extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        Store store = Aims.createDefaultStore();
        for (int i = 1; i <= 5; i++) {
            store.addMedia(new DigitalVideoDisc("Nature Documentary " + i,
                    "Documentary", "Alex Lee", 40 + i, 5 + i));
        }
        Book book = new Book("Java Fundamentals", "Programming", 15);
        book.addAuthor("A. Nguyen");
        store.addMedia(book);

        var controller = new ViewStoreController(store, new Cart());
        stage.setScene(new Scene(CustomerApplication.loadView("Store", controller)));
        stage.setTitle("Store");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
