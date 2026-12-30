package hust.soict.computerscience.test.media;

import hust.soict.computerscience.aims.exception.PlayerException;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import hust.soict.computerscience.aims.media.Track;

public class MediaTest {
    public static void main(String[] args) {
        Track firstTrack = new Track("Song", 4);
        Track equalTrack = new Track("Song", 4);
        Track differentTrack = new Track("Song", 5);
        assert firstTrack.equals(equalTrack);
        assert firstTrack.hashCode() == equalTrack.hashCode();
        assert !firstTrack.equals(differentTrack);
        assert !firstTrack.equals("Song");

        CompactDisc cd = new CompactDisc(
                "Album", "Music", "Director", "Artist", 20.00f);
        assert cd.addTrack(firstTrack);
        assert !cd.addTrack(equalTrack);
        assert cd.addTrack(differentTrack);
        assert cd.getLength() == 9;
        assert cd.removeTrack(differentTrack);
        assert !cd.removeTrack(differentTrack);
        assert cd.getLength() == 4;

        Book book = new Book("Book", "Education", 10.00f);
        book.addAuthor("Author");
        book.addAuthor("Author");
        book.setContent("one two three");
        assert book.getAuthors().size() == 1;
        assert book.getContentLength() == 3;
        book.removeAuthor("Author");
        assert book.getAuthors().isEmpty();

        DigitalVideoDisc dvd = new DigitalVideoDisc(
                "DVD", "Film", "Director", 90, 20.00f);
        Book sameTitle = new Book("DVD", "Book", 20.00f);
        assert dvd.equals(sameTitle);
        assert dvd.hashCode() == sameTitle.hashCode();
        assert !dvd.equals(firstTrack);
        assert dvd instanceof Playable;
        assert cd instanceof Playable;
        assert firstTrack instanceof Playable;

        List<Media> media = new ArrayList<>();
        media.add(new Book("Beta", "Test", 15.00f));
        media.add(new Book("Alpha", "Test", 10.00f));
        media.add(new Book("Alpha", "Test", 20.00f));

        Collections.sort(media, Media.COMPARE_BY_TITLE_COST);
        assert media.get(0).getTitle().equals("Alpha");
        assert media.get(0).getCost() == 20.00f;
        assert media.get(1).getCost() == 10.00f;

        Collections.sort(media, Media.COMPARE_BY_COST_TITLE);
        assert media.get(0).getCost() == 20.00f;
        assert media.get(1).getCost() == 15.00f;

        List<Media> polymorphicMedia = List.of(book, dvd, cd);
        for (Media item : polymorphicMedia) {
            assert !item.toString().isBlank();
        }

        try {
            dvd.play();
            firstTrack.play();
            cd.play();
        } catch (PlayerException error) {
            throw new AssertionError(error);
        }
        expectFailure(new Track("Invalid", 0));
        expectFailure(new DigitalVideoDisc("Invalid DVD"));
        expectFailure(new CompactDisc("Empty CD", "Music", "Director", "Artist", 1));
        cd.addTrack(new Track("Broken", 0));
        assert cd.getLength() > 0;
        PlayerException error = expectFailure(cd);
        assert error.getCause() instanceof PlayerException;
        assert error.getMessage().contains("Broken");
        System.out.println("MediaTest passed.");
    }

    private static PlayerException expectFailure(Playable playable) {
        try {
            playable.play();
            throw new AssertionError("Invalid playback succeeded");
        } catch (PlayerException expected) {
            return expected;
        }
    }
}
