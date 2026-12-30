package hust.soict.computerscience.javafx;

import java.io.IOException;
import java.net.URL;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Painter extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        URL layout = Painter.class.getResource("Painter.fxml");
        if (layout == null) {
            throw new IOException("Painter.fxml is missing from the Painter package on the classpath.");
        }
        Parent root = FXMLLoader.load(layout);
        stage.setTitle("Painter");
        stage.setScene(new Scene(root));
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
