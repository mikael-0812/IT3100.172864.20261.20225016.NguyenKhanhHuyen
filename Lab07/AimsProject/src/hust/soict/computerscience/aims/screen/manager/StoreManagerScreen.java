package hust.soict.computerscience.aims.screen.manager;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.util.List;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;

import hust.soict.computerscience.aims.Aims;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.store.Store;

@SuppressWarnings({"serial", "this-escape"})
public class StoreManagerScreen extends JFrame {
    private static final long serialVersionUID = 1L;

    private final Store store;
    private JScrollPane storeScrollPane;

    public StoreManagerScreen(Store store) {
        if (store == null) {
            throw new IllegalArgumentException("Store cannot be null.");
        }
        this.store = store;

        Container contentPane = getContentPane();
        contentPane.setLayout(new BorderLayout());
        contentPane.add(createNorth(), BorderLayout.NORTH);
        storeScrollPane = new JScrollPane(createCenter());
        contentPane.add(storeScrollPane, BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("AIMS Store Manager");
        setSize(1024, 768);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public Store getStore() {
        return store;
    }

    public void refreshStoreView() {
        Container contentPane = getContentPane();
        contentPane.remove(storeScrollPane);
        storeScrollPane = new JScrollPane(createCenter());
        contentPane.add(storeScrollPane, BorderLayout.CENTER);
        contentPane.revalidate();
        contentPane.repaint();
    }

    private JPanel createNorth() {
        JPanel north = new JPanel();
        north.setLayout(new BoxLayout(north, BoxLayout.Y_AXIS));
        north.add(createMenuBar());
        north.add(createHeader());
        return north;
    }

    private JMenuBar createMenuBar() {
        JMenu menu = new JMenu("Options");

        JMenuItem viewStoreItem = new JMenuItem("View store");
        viewStoreItem.addActionListener(event -> refreshStoreView());
        menu.add(viewStoreItem);

        JMenu updateStoreMenu = new JMenu("Update Store");
        JMenuItem addBookItem = new JMenuItem("Add Book");
        JMenuItem addCompactDiscItem = new JMenuItem("Add CD");
        JMenuItem addDigitalVideoDiscItem = new JMenuItem("Add DVD");

        addBookItem.addActionListener(event -> openAddBookScreen());
        addCompactDiscItem.addActionListener(event -> openAddCompactDiscScreen());
        addDigitalVideoDiscItem.addActionListener(event -> openAddDigitalVideoDiscScreen());

        updateStoreMenu.add(addBookItem);
        updateStoreMenu.add(addCompactDiscItem);
        updateStoreMenu.add(addDigitalVideoDiscItem);
        menu.add(updateStoreMenu);

        JMenuBar menuBar = new JMenuBar();
        menuBar.setLayout(new FlowLayout(FlowLayout.LEFT));
        menuBar.add(menu);
        return menuBar;
    }

    private JPanel createHeader() {
        JPanel header = new JPanel();
        header.setLayout(new BoxLayout(header, BoxLayout.X_AXIS));

        JLabel title = new JLabel("AIMS");
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 50));
        title.setForeground(Color.CYAN);

        header.add(Box.createRigidArea(new Dimension(10, 10)));
        header.add(title);
        header.add(Box.createHorizontalGlue());
        header.add(Box.createRigidArea(new Dimension(10, 10)));
        return header;
    }

    public JPanel createCenter() {
        JPanel center = new JPanel();
        center.setLayout(new GridLayout(0, 3, 2, 2));

        List<Media> mediaInStore = store.getItemsInStore();
        if (mediaInStore.isEmpty()) {
            center.setLayout(new BorderLayout());
            center.add(new JLabel("The store is empty.", JLabel.CENTER), BorderLayout.CENTER);
            return center;
        }

        for (Media media : mediaInStore) {
            center.add(new MediaStore(media));
        }
        return center;
    }

    private void openAddBookScreen() {
        new AddBookToStoreScreen(store);
        dispose();
    }

    private void openAddCompactDiscScreen() {
        new AddCompactDiscToStoreScreen(store);
        dispose();
    }

    private void openAddDigitalVideoDiscScreen() {
        new AddDigitalVideoDiscToStoreScreen(store);
        dispose();
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new StoreManagerScreen(Aims.createDefaultStore()));
    }
}
