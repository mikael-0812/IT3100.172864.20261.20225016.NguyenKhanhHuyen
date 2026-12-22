package hust.soict.computerscience.aims.screen.manager;

import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Track;
import hust.soict.computerscience.aims.store.Store;

@SuppressWarnings("this-escape")
public class AddCompactDiscToStoreScreen extends AddItemToStoreScreen {
    private static final long serialVersionUID = 1L;

    private final JTextField directorField = new JTextField(24);
    private final JTextField artistField = new JTextField(24);
    private final JTextArea tracksArea = new JTextArea(6, 24);

    public AddCompactDiscToStoreScreen(Store store) {
        super(store);
        tracksArea.setLineWrap(true);
        tracksArea.setWrapStyleWord(true);
        initializeScreen("Add CD to Store");
    }

    @Override
    protected int addSpecificFields(JPanel form, int startRow) {
        int row = startRow;
        addFormRow(form, row++, "Director", directorField);
        addFormRow(form, row++, "Artist", artistField);
        addFormRow(form, row++, "Tracks, one title:length per line",
                new JScrollPane(tracksArea));
        return row;
    }

    @Override
    protected Media createMediaFromFields() {
        return buildCompactDisc(
                titleField.getText(),
                categoryField.getText(),
                directorField.getText(),
                artistField.getText(),
                costField.getText(),
                tracksArea.getText());
    }

    public static CompactDisc buildCompactDisc(
            String title, String category, String director,
            String artist, String cost, String tracks) {
        CompactDisc compactDisc = new CompactDisc(
                requireText(title, "Title"),
                requireText(category, "Category"),
                requireText(director, "Director"),
                requireText(artist, "Artist"),
                parseNonNegativeCost(cost));

        String normalizedTracks = requireText(tracks, "Tracks");
        for (String trackSpecification : normalizedTracks.split("\\R")) {
            String normalizedTrack = trackSpecification.trim();
            if (normalizedTrack.isEmpty()) {
                continue;
            }
            int separator = normalizedTrack.lastIndexOf(':');
            if (separator <= 0 || separator == normalizedTrack.length() - 1) {
                throw new IllegalArgumentException(
                        "Each track must use the format title:length.");
            }
            String trackTitle = requireText(
                    normalizedTrack.substring(0, separator), "Track title");
            int trackLength = parsePositiveLength(
                    normalizedTrack.substring(separator + 1), "Track length");
            if (!compactDisc.addTrack(new Track(trackTitle, trackLength))) {
                throw new IllegalArgumentException(
                        "Duplicate track: " + trackTitle + ".");
            }
        }
        if (compactDisc.getTracks().isEmpty()) {
            throw new IllegalArgumentException("At least one track is required.");
        }
        return compactDisc;
    }
}
