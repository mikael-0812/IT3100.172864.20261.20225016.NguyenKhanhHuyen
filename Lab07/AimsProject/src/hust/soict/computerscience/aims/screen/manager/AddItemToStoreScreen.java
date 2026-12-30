package hust.soict.computerscience.aims.screen.manager;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.store.Store;

@SuppressWarnings("serial")
public abstract class AddItemToStoreScreen extends JFrame {
    private static final long serialVersionUID = 1L;

    protected final Store store;
    protected final JTextField titleField = new JTextField(24);
    protected final JTextField categoryField = new JTextField(24);
    protected final JTextField costField = new JTextField(24);

    protected AddItemToStoreScreen(Store store) {
        if (store == null) {
            throw new IllegalArgumentException("Store cannot be null.");
        }
        this.store = store;
    }

    protected final void initializeScreen(String heading) {
        setLayout(new BorderLayout());
        add(createNorth(heading), BorderLayout.NORTH);

        JPanel form = new JPanel(new GridBagLayout());
        int row = 0;
        addFormRow(form, row++, "Title", titleField);
        addFormRow(form, row++, "Category", categoryField);
        addFormRow(form, row++, "Cost", costField);
        row = addSpecificFields(form, row);
        addButtons(form, row);
        add(form, BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setTitle(heading);
        setSize(720, 560);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    protected abstract int addSpecificFields(JPanel form, int startRow);

    protected abstract Media createMediaFromFields();

    protected final void addFormRow(
            JPanel panel, int row, String labelText, Component component) {
        GridBagConstraints labelConstraints = new GridBagConstraints();
        labelConstraints.gridx = 0;
        labelConstraints.gridy = row;
        labelConstraints.anchor = GridBagConstraints.LINE_END;
        labelConstraints.insets = new Insets(8, 12, 8, 8);
        panel.add(new JLabel(labelText + ":"), labelConstraints);

        GridBagConstraints fieldConstraints = new GridBagConstraints();
        fieldConstraints.gridx = 1;
        fieldConstraints.gridy = row;
        fieldConstraints.weightx = 1;
        fieldConstraints.fill = GridBagConstraints.HORIZONTAL;
        fieldConstraints.insets = new Insets(8, 8, 8, 12);
        panel.add(component, fieldConstraints);
    }

    private JPanel createNorth(String heading) {
        JPanel north = new JPanel();
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.add(createMenuBar());

        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.X_AXIS));
        JLabel title = new JLabel(heading);
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 32));
        title.setForeground(Color.CYAN.darker());
        header.add(Box.createRigidArea(new Dimension(12, 12)));
        header.add(title);
        header.add(Box.createHorizontalGlue());
        north.add(header);
        return north;
    }

    private JMenuBar createMenuBar() {
        JMenu optionsMenu = new JMenu("Options");
        JMenuItem viewStoreItem = new JMenuItem("View store");
        viewStoreItem.addActionListener(event -> openStoreScreen());
        optionsMenu.add(viewStoreItem);

        JMenu updateStoreMenu = new JMenu("Update Store");
        JMenuItem addBookItem = new JMenuItem("Add Book");
        JMenuItem addCompactDiscItem = new JMenuItem("Add CD");
        JMenuItem addDigitalVideoDiscItem = new JMenuItem("Add DVD");
        addBookItem.addActionListener(event -> openBookScreen());
        addCompactDiscItem.addActionListener(event -> openCompactDiscScreen());
        addDigitalVideoDiscItem.addActionListener(event -> openDigitalVideoDiscScreen());
        updateStoreMenu.add(addBookItem);
        updateStoreMenu.add(addCompactDiscItem);
        updateStoreMenu.add(addDigitalVideoDiscItem);
        optionsMenu.add(updateStoreMenu);

        JMenuBar menuBar = new JMenuBar();
        menuBar.setLayout(new FlowLayout(FlowLayout.LEFT));
        menuBar.add(optionsMenu);
        return menuBar;
    }

    private void addButtons(JPanel form, int row) {
        JButton addButton = new JButton("Add to store");
        JButton cancelButton = new JButton("Cancel");
        addButton.addActionListener(event -> submitMedia());
        cancelButton.addActionListener(event -> openStoreScreen());

        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttons.add(addButton);
        buttons.add(cancelButton);

        GridBagConstraints constraints = new GridBagConstraints();
        constraints.gridx = 0;
        constraints.gridy = row;
        constraints.gridwidth = 2;
        constraints.insets = new Insets(16, 8, 8, 8);
        form.add(buttons, constraints);
    }

    private void submitMedia() {
        try {
            Media media = createMediaFromFields();
            if (!store.addMedia(media)) {
                JOptionPane.showMessageDialog(
                        this,
                        "The store is full or a medium with the same title and cost already exists.",
                        "Cannot add media",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }
            JOptionPane.showMessageDialog(
                    this,
                    media.getTitle() + " was added to the store.",
                    "Media added",
                    JOptionPane.INFORMATION_MESSAGE);
            openStoreScreen();
        } catch (IllegalArgumentException exception) {
            JOptionPane.showMessageDialog(
                    this,
                    exception.getMessage(),
                    "Invalid input",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    private void openStoreScreen() {
        new StoreManagerScreen(store);
        dispose();
    }

    private void openBookScreen() {
        new AddBookToStoreScreen(store);
        dispose();
    }

    private void openCompactDiscScreen() {
        new AddCompactDiscToStoreScreen(store);
        dispose();
    }

    private void openDigitalVideoDiscScreen() {
        new AddDigitalVideoDiscToStoreScreen(store);
        dispose();
    }

    public static String requireText(String value, String fieldName) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(fieldName + " cannot be empty.");
        }
        return value.trim();
    }

    public static float parseNonNegativeCost(String value) {
        String normalizedValue = requireText(value, "Cost");
        try {
            float cost = Float.parseFloat(normalizedValue);
            if (!Float.isFinite(cost) || cost < 0) {
                throw new IllegalArgumentException("Cost must be a non-negative number.");
            }
            return cost;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Cost must be a valid number.");
        }
    }

    public static int parsePositiveLength(String value, String fieldName) {
        String normalizedValue = requireText(value, fieldName);
        try {
            int length = Integer.parseInt(normalizedValue);
            if (length <= 0) {
                throw new IllegalArgumentException(fieldName + " must be positive.");
            }
            return length;
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException(fieldName + " must be a valid integer.");
        }
    }
}
