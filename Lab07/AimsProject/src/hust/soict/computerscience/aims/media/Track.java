package hust.soict.computerscience.aims.media;

import hust.soict.computerscience.aims.exception.PlayerException;

import java.util.Objects;

public class Track implements Playable {
    private final String title;
    private final int length;

    public Track(String title, int length) {
        this.title = Media.requireTitle(title);
        this.length = length;
    }

    public String getTitle() {
        return title;
    }

    public int getLength() {
        return length;
    }

    @Override
    public void play() throws PlayerException {
        if (getLength() <= 0) {
            String message = "Track '" + getTitle() + "' cannot be played: length must be positive.";
            System.err.println(message);
            throw new PlayerException(message);
        }
        System.out.println("Playing track: " + title);
        System.out.println("Track length: " + length);
    }

    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof Track)) {
            return false;
        }
        Track track = (Track) object;
        return length == track.length && Objects.equals(title, track.title);
    }

    @Override
    public int hashCode() {
        return Objects.hash(title, length);
    }

    @Override
    public String toString() {
        return "Track - " + title + " - " + length + " minutes";
    }
}
