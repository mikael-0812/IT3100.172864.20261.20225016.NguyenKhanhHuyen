package hust.soict.computerscience.test.manager;

import java.awt.Component;
import java.awt.Container;
import java.util.List;

import javax.swing.JButton;
import javax.swing.SwingUtilities;

import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.screen.manager.AddBookToStoreScreen;
import hust.soict.computerscience.aims.screen.manager.AddCompactDiscToStoreScreen;
import hust.soict.computerscience.aims.screen.manager.AddDigitalVideoDiscToStoreScreen;
import hust.soict.computerscience.aims.screen.manager.AddItemToStoreScreen;
import hust.soict.computerscience.aims.screen.manager.MediaStore;
import hust.soict.computerscience.aims.store.Store;

public class ManagerLogicTest {
    public static void main(String[] args) throws Exception {
        Book book = AddBookToStoreScreen.buildBook(
                "Design Patterns", "Programming", "25.50",
                "Erich Gamma, Richard Helm", "Reusable object oriented software");
        assert book.getAuthors().size() == 2;
        assert book.getContentLength() == 4;

        DigitalVideoDisc dvd = AddDigitalVideoDiscToStoreScreen.buildDigitalVideoDisc(
                "The Lion King", "Animation", "Roger Allers", "87", "19.95");
        assert dvd.getLength() == 87;

        CompactDisc compactDisc = AddCompactDiscToStoreScreen.buildCompactDisc(
                "Album", "Music", "Director", "Artist", "12.5",
                "Opening:4\nFinale:5");
        assert compactDisc.getTracks().size() == 2;
        assert compactDisc.getLength() == 9;

        Store store = new Store();
        List<Media> storeView = store.getItemsInStore();
        assert storeView.isEmpty();
        assert store.addMedia(book);
        assert storeView.size() == 1;

        boolean viewIsReadOnly = false;
        try {
            storeView.add(dvd);
        } catch (UnsupportedOperationException exception) {
            viewIsReadOnly = true;
        }
        assert viewIsReadOnly;

        boolean invalidCostRejected = false;
        try {
            AddItemToStoreScreen.parseNonNegativeCost("-1");
        } catch (IllegalArgumentException exception) {
            invalidCostRejected = true;
        }
        assert invalidCostRejected;

        boolean invalidTrackRejected = false;
        try {
            AddCompactDiscToStoreScreen.buildCompactDisc(
                    "Broken", "Music", "Director", "Artist", "1", "No length");
        } catch (IllegalArgumentException exception) {
            invalidTrackRejected = true;
        }
        assert invalidTrackRejected;

        assert MediaStore.buildDetailLines(book).stream()
                .anyMatch(line -> line.startsWith("Authors:"));
        assert MediaStore.buildDetailLines(compactDisc).stream()
                .anyMatch(line -> line.equals("Tracks: 2"));
        assert MediaStore.buildPlaybackText(dvd).contains("Playing DVD");
        assert MediaStore.buildPlaybackText(compactDisc).contains("Playing track: Opening");
        assert MediaStore.buildPlaybackText(book).contains("cannot be played");

        int[] buttonCounts = new int[2];
        SwingUtilities.invokeAndWait(() -> {
            buttonCounts[0] = countButtons(new MediaStore(book));
            buttonCounts[1] = countButtons(new MediaStore(dvd));
        });
        assert buttonCounts[0] == 0;
        assert buttonCounts[1] == 1;

        System.out.println("ManagerLogicTest passed.");
    }

    private static int countButtons(Container container) {
        int count = 0;
        for (Component component : container.getComponents()) {
            if (component instanceof JButton) {
                count++;
            }
            if (component instanceof Container) {
                count += countButtons((Container) component);
            }
        }
        return count;
    }
}
