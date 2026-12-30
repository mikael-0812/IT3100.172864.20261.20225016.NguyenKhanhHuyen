package hust.soict.computerscience.aims.screen.manager;

import hust.soict.computerscience.aims.exception.PlayerException;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dialog;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Window;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;

import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import hust.soict.computerscience.aims.media.Track;

@SuppressWarnings({"serial", "this-escape"})
public class MediaStore extends JPanel {
    private static final long serialVersionUID = 1L;

    private final Media media;

    public MediaStore(Media media) {
        if (media == null) {
            throw new IllegalArgumentException("Media cannot be null.");
        }
        this.media = media;
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel title = createCenteredLabel(media.getTitle());
        title.setFont(new Font(title.getFont().getName(), Font.PLAIN, 15));
        add(Box.createVerticalGlue());
        add(title);

        for (String detail : buildDetailLines(media)) {
            add(createCenteredLabel(detail));
        }

        JLabel cost = createCenteredLabel(
                String.format(Locale.US, "%.2f $", media.getCost()));
        cost.setFont(cost.getFont().deriveFont(Font.BOLD));
        add(cost);
        add(Box.createVerticalGlue());

        JPanel buttonContainer = new JPanel(new FlowLayout(FlowLayout.CENTER));
        if (media instanceof Playable) {
            JButton playButton = new JButton("Play");
            playButton.addActionListener(event -> showPlayDialog());
            buttonContainer.add(playButton);
        }
        add(buttonContainer);
        add(Box.createRigidArea(new Dimension(0, 8)));
        setBorder(BorderFactory.createLineBorder(Color.BLACK));
    }

    public Media getMedia() {
        return media;
    }

    private JLabel createCenteredLabel(String text) {
        JLabel label = new JLabel(text, SwingConstants.CENTER);
        label.setAlignmentX(CENTER_ALIGNMENT);
        return label;
    }

    public static List<String> buildDetailLines(Media media) {
        List<String> lines = new ArrayList<>();
        lines.add("Category: " + media.getCategory());
        if (media instanceof Book) {
            Book book = (Book) media;
            lines.add("Authors: " + book.getAuthors());
            lines.add("Content length: " + book.getContentLength() + " tokens");
        } else if (media instanceof CompactDisc) {
            CompactDisc compactDisc = (CompactDisc) media;
            lines.add("Artist: " + compactDisc.getArtist());
            lines.add("Director: " + compactDisc.getDirector());
            lines.add("Length: " + compactDisc.getLength() + " minutes");
            lines.add("Tracks: " + compactDisc.getTracks().size());
        } else if (media instanceof DigitalVideoDisc) {
            DigitalVideoDisc digitalVideoDisc = (DigitalVideoDisc) media;
            lines.add("Director: " + digitalVideoDisc.getDirector());
            lines.add("Length: " + digitalVideoDisc.getLength() + " minutes");
        }
        return lines;
    }

    public static String buildPlaybackText(Media media) {
        if (media instanceof DigitalVideoDisc) {
            DigitalVideoDisc digitalVideoDisc = (DigitalVideoDisc) media;
            if (digitalVideoDisc.getLength() <= 0) {
                return "The DVD cannot be played because its length is not positive.";
            }
            return "Playing DVD: " + digitalVideoDisc.getTitle()
                    + "\nDVD length: " + digitalVideoDisc.getLength();
        }
        if (media instanceof CompactDisc) {
            CompactDisc compactDisc = (CompactDisc) media;
            if (compactDisc.getTracks().isEmpty() || compactDisc.getLength() <= 0) {
                return "The CD cannot be played because it has no playable length.";
            }
            StringBuilder output = new StringBuilder();
            output.append("Playing CD: ").append(compactDisc.getTitle());
            output.append("\nCD length: ").append(compactDisc.getLength());
            for (Track track : compactDisc.getTracks()) {
                if (track.getLength() <= 0) {
                    output.append("\nThe track ").append(track.getTitle())
                            .append(" cannot be played.");
                } else {
                    output.append("\nPlaying track: ").append(track.getTitle());
                    output.append("\nTrack length: ").append(track.getLength());
                }
            }
            return output.toString();
        }
        return "This media type cannot be played.";
    }

    private void showPlayDialog() {
        try {
            ((Playable) media).play();
        } catch (PlayerException error) {
            javax.swing.JOptionPane.showMessageDialog(this, error.getMessage(),
                    "Playback error", javax.swing.JOptionPane.ERROR_MESSAGE);
            return;
        }
        Window owner = SwingUtilities.getWindowAncestor(this);
        JDialog dialog = new JDialog(
                owner, "Playing " + media.getTitle(), Dialog.ModalityType.APPLICATION_MODAL);
        JTextArea playbackText = new JTextArea(buildPlaybackText(media));
        playbackText.setEditable(false);
        playbackText.setLineWrap(true);
        playbackText.setWrapStyleWord(true);
        playbackText.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton closeButton = new JButton("Close");
        closeButton.addActionListener(event -> dialog.dispose());
        JPanel buttons = new JPanel(new FlowLayout(FlowLayout.CENTER));
        buttons.add(closeButton);

        dialog.setLayout(new BorderLayout());
        dialog.add(new JScrollPane(playbackText), BorderLayout.CENTER);
        dialog.add(buttons, BorderLayout.SOUTH);
        dialog.setSize(420, 280);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
}
