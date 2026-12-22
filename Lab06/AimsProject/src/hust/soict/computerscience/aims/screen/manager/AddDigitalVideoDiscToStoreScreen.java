package hust.soict.computerscience.aims.screen.manager;

import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.store.Store;

@SuppressWarnings("this-escape")
public class AddDigitalVideoDiscToStoreScreen extends AddItemToStoreScreen {
    private static final long serialVersionUID = 1L;

    private final JTextField directorField = new JTextField(24);
    private final JTextField lengthField = new JTextField(24);

    public AddDigitalVideoDiscToStoreScreen(Store store) {
        super(store);
        initializeScreen("Add DVD to Store");
    }

    @Override
    protected int addSpecificFields(JPanel form, int startRow) {
        int row = startRow;
        addFormRow(form, row++, "Director", directorField);
        addFormRow(form, row++, "Length in minutes", lengthField);
        return row;
    }

    @Override
    protected Media createMediaFromFields() {
        return buildDigitalVideoDisc(
                titleField.getText(),
                categoryField.getText(),
                directorField.getText(),
                lengthField.getText(),
                costField.getText());
    }

    public static DigitalVideoDisc buildDigitalVideoDisc(
            String title, String category, String director,
            String length, String cost) {
        return new DigitalVideoDisc(
                requireText(title, "Title"),
                requireText(category, "Category"),
                requireText(director, "Director"),
                parsePositiveLength(length, "Length"),
                parseNonNegativeCost(cost));
    }
}
