package hust.soict.computerscience.aims.screen.customer;

import java.io.IOException;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Alert;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import hust.soict.computerscience.aims.Aims;
import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.screen.customer.controller.ViewStoreController;

public class CustomerApplication extends Application {
    public static Parent loadView(String name, Object controller) throws IOException {
        var resource = CustomerApplication.class.getResource("view/" + name + ".fxml");
        if (resource == null) {
            throw new IOException("Missing resource: " + name + ".fxml");
        }
        FXMLLoader loader = new FXMLLoader(resource);
        loader.setController(controller);
        return loader.load();
    }

    public static void switchView(Scene scene, String name, Object controller) {
        try {
            scene.setRoot(loadView(name, controller));
        } catch (IOException error) {
            showLoadError(error);
        }
    }

    private static void showLoadError(IOException error) {
        error.printStackTrace();
        new Alert(Alert.AlertType.ERROR, "Cannot load screen: " + error.getMessage()).showAndWait();
    }

    @Override
    public void start(Stage stage) {
        var controller = new ViewStoreController(Aims.createDefaultStore(), new Cart());
        try {
            stage.setScene(new Scene(loadView("Store", controller)));
        } catch (IOException error) {
            showLoadError(error);
            return;
        }
        stage.setTitle("AIMS Customer");
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
