package hust.soict.computerscience.aims.screen.customer.controller;

import hust.soict.computerscience.aims.exception.PlayerException;

import java.util.Locale;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import hust.soict.computerscience.aims.screen.manager.MediaStore;

public class ItemController {
    private final Cart cart;
    private Media media;
    @FXML private Label lblTitle;
    @FXML private Label lblCost;
    @FXML private Button btnPlay;

    public ItemController(Cart cart) {
        this.cart = cart;
    }

    public void setData(Media media) {
        this.media = media;
        lblTitle.setText(media.getTitle());
        lblCost.setText(price(media.getCost()));
        btnPlay.setVisible(media instanceof Playable);
        btnPlay.setManaged(btnPlay.isVisible());
    }

    static String price(float amount) {
        return String.format(Locale.US, "%.2f $", amount);
    }

    @FXML
    private void btnAddToCartClicked() {
        boolean added = cart.addMedia(media);
        String message = added ? media.getTitle() + " added to cart."
                : cart.size() >= Cart.MAX_NUMBERS_ORDERED ? "The cart is full."
                : media.getTitle() + " is already in the cart.";
        new Alert(added ? Alert.AlertType.INFORMATION : Alert.AlertType.WARNING, message).showAndWait();
    }

    @FXML
    private void btnPlayClicked() {
        play(media);
    }

    static void play(Media media) {
        if (media instanceof Playable playable) {
            try {
                playable.play();
                new Alert(Alert.AlertType.INFORMATION, MediaStore.buildPlaybackText(media)).showAndWait();
            } catch (PlayerException error) {
                new Alert(Alert.AlertType.ERROR, error.getMessage()).showAndWait();
            }
        }
    }
}
