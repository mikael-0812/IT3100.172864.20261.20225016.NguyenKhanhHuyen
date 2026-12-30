package hust.soict.computerscience.javafx;

import javafx.fxml.FXML;
import javafx.scene.control.RadioButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;

public class PainterController {
    @FXML
    private Pane drawingAreaPane;
    @FXML
    private RadioButton eraser;

    private double lastX;
    private double lastY;

    @FXML
    private void initialize() {
        Rectangle clip = new Rectangle();
        clip.widthProperty().bind(drawingAreaPane.widthProperty());
        clip.heightProperty().bind(drawingAreaPane.heightProperty());
        drawingAreaPane.setClip(clip);
    }

    @FXML
    private void drawingAreaMouseDragged(MouseEvent event) {
        double x = event.getX();
        double y = event.getY();
        double radius = eraser.isSelected() ? 10 : 3;
        Color color = eraser.isSelected() ? Color.WHITE : Color.BLACK;

        if (event.getEventType() == MouseEvent.MOUSE_PRESSED) {
            lastX = x;
            lastY = y;
        }

        double distance = Math.hypot(x - lastX, y - lastY);
        int steps = Math.max(1, (int) Math.ceil(distance / radius));
        for (int i = 1; i <= steps; i++) {
            double fraction = (double) i / steps;
            Circle dot = new Circle(lastX + (x - lastX) * fraction,
                    lastY + (y - lastY) * fraction, radius, color);
            dot.setMouseTransparent(true);
            dot.setManaged(false);
            drawingAreaPane.getChildren().add(dot);
        }
        lastX = x;
        lastY = y;
    }

    @FXML
    private void clearButtonPressed() {
        drawingAreaPane.getChildren().clear();
    }
}
