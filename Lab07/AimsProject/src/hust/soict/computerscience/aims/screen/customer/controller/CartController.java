package hust.soict.computerscience.aims.screen.customer.controller;

import java.util.Locale;
import javafx.beans.binding.Bindings;
import javafx.collections.transformation.FilteredList;
import javafx.collections.transformation.SortedList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import hust.soict.computerscience.aims.screen.customer.CustomerApplication;
import hust.soict.computerscience.aims.store.Store;

public class CartController {
    private final Store store;
    private final Cart cart;
    private final FilteredList<Media> filtered;
    @FXML private TextField tfFilter;
    @FXML private RadioButton radioBtnFilterId;
    @FXML private RadioButton radioBtnFilterTitle;
    @FXML private TableView<Media> tblMedia;
    @FXML private TableColumn<Media, Integer> colMediaId;
    @FXML private TableColumn<Media, String> colMediaTitle;
    @FXML private TableColumn<Media, String> colMediaCategory;
    @FXML private TableColumn<Media, Float> colMediaCost;
    @FXML private Button btnPlay;
    @FXML private Button btnRemove;
    @FXML private Label costLabel;

    public CartController(Store store, Cart cart) {
        this.store = store;
        this.cart = cart;
        filtered = new FilteredList<>(cart.getItemsOrdered());
    }

    @FXML
    private void initialize() {
        colMediaId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colMediaTitle.setCellValueFactory(new PropertyValueFactory<>("title"));
        colMediaCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colMediaCost.setCellValueFactory(new PropertyValueFactory<>("cost"));
        colMediaCost.setCellFactory(column -> new TableCell<>() {
            @Override
            protected void updateItem(Float value, boolean empty) {
                super.updateItem(value, empty);
                setText(empty || value == null ? null : ItemController.price(value));
            }
        });
        tblMedia.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        SortedList<Media> sorted = new SortedList<>(filtered);
        sorted.comparatorProperty().bind(tblMedia.comparatorProperty());
        tblMedia.setItems(sorted);
        updateButtonBar(null);
        tblMedia.getSelectionModel().selectedItemProperty().addListener(
                (observable, previous, current) -> updateButtonBar(current));
        costLabel.textProperty().bind(Bindings.createStringBinding(
                () -> ItemController.price(cart.totalCost()), cart.getItemsOrdered()));
        tfFilter.textProperty().addListener((observable, oldText, newText) -> showFilteredMedia());
        radioBtnFilterTitle.getToggleGroup().selectedToggleProperty().addListener(
                (observable, previous, current) -> showFilteredMedia());
    }

    private void updateButtonBar(Media media) {
        btnRemove.setVisible(media != null);
        btnPlay.setVisible(media instanceof Playable);
    }

    private void showFilteredMedia() {
        String query = tfFilter.getText().strip().toLowerCase(Locale.ROOT);
        boolean byId = radioBtnFilterId.isSelected();
        filtered.setPredicate(media -> query.isEmpty() || (byId
                ? Integer.toString(media.getId()).equals(query)
                : media.getTitle().toLowerCase(Locale.ROOT).contains(query)));
    }

    @FXML
    private void btnRemovePressed() {
        Media media = tblMedia.getSelectionModel().getSelectedItem();
        if (media != null) {
            cart.removeMedia(media);
            tblMedia.getSelectionModel().clearSelection();
        }
    }

    @FXML
    private void btnPlayPressed() {
        ItemController.play(tblMedia.getSelectionModel().getSelectedItem());
    }

    @FXML
    private void btnPlaceOrderPressed() {
        if (cart.isEmpty()) {
            new Alert(Alert.AlertType.WARNING, "Your cart is empty.").showAndWait();
            return;
        }
        cart.clear();
        tfFilter.clear();
        new Alert(Alert.AlertType.INFORMATION, "Order placed successfully.").showAndWait();
    }

    @FXML
    private void btnViewStorePressed() {
        CustomerApplication.switchView(tblMedia.getScene(), "Store", new ViewStoreController(store, cart));
    }
}
