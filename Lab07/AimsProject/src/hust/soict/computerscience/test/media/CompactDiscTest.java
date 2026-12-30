package hust.soict.computerscience.test.media;

import hust.soict.computerscience.aims.exception.PlayerException;

import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.Track;

public class CompactDiscTest {
    public static void main(String[] args) {
        CompactDisc compactDisc = new CompactDisc(
                "Test Album", "Music", "Director", "Artist", 12.50f);
        Track first = new Track("First", 3);
        Track second = new Track("Second", 5);

        assert compactDisc.addTrack(first);
        assert compactDisc.addTrack(second);
        assert !compactDisc.addTrack(new Track("First", 3));
        assert compactDisc.getLength() == 8;
        assert compactDisc.removeTrack(first);
        assert compactDisc.getLength() == 5;
        try {
            compactDisc.play();
        } catch (PlayerException error) {
            throw new AssertionError(error);
        }

        System.out.println("CompactDiscTest passed.");
    }
}
