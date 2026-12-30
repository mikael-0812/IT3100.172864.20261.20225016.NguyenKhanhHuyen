package hust.soict.computerscience.aims.screen.customer.controller;

import java.io.IOException;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.screen.customer.CustomerApplication;
import hust.soict.computerscience.aims.store.Store;

public class ViewStoreController {
    private final Store store;
    private final Cart cart;
    @FXML private GridPane gridPane;
    @FXML private Button btnViewCart;

    public ViewStoreController(Store store, Cart cart) {
        this.store = store;
        this.cart = cart;
    }

    @FXML
    private void initialize() throws IOException {
        int index = 0;
        for (var media : store.getItemsInStore()) {
            ItemController controller = new ItemController(cart);
            var item = CustomerApplication.loadView("Item", controller);
            controller.setData(media);
            gridPane.add(item, index % 3, index / 3);
            GridPane.setMargin(item, new Insets(20, 10, 10, 10));
            index++;
        }
    }

    @FXML
    private void btnViewCartPressed() {
        CustomerApplication.switchView(btnViewCart.getScene(), "Cart", new CartController(store, cart));
    }
}
