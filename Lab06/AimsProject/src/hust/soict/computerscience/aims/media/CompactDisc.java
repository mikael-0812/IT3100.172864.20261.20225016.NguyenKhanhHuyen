package hust.soict.computerscience.aims.media;

import java.util.ArrayList;
import java.util.List;

public class CompactDisc extends Disc implements Playable {
    private final String artist;
    private final ArrayList<Track> tracks = new ArrayList<>();

    public CompactDisc(String title, String category, String director,
                       String artist, float cost) {
        super(title, category, director, cost);
        this.artist = artist;
    }

    public String getArtist() {
        return artist;
    }

    public List<Track> getTracks() {
        return new ArrayList<>(tracks);
    }

    public boolean addTrack(Track track) {
        if (track == null || tracks.contains(track)) {
            System.out.println("The track is already on the CD.");
            return false;
        }
        tracks.add(track);
        System.out.println("The track has been added to the CD.");
        return true;
    }

    public boolean removeTrack(Track track) {
        if (!tracks.remove(track)) {
            System.out.println("The track was not found on the CD.");
            return false;
        }
        System.out.println("The track has been removed from the CD.");
        return true;
    }

    @Override
    public int getLength() {
        int totalLength = 0;
        for (Track track : tracks) {
            totalLength += track.getLength();
        }
        return totalLength;
    }

    @Override
    public void play() {
        if (tracks.isEmpty() || getLength() <= 0) {
            System.out.println("The CD cannot be played because it has no playable length.");
            return;
        }
        System.out.println("Playing CD: " + getTitle());
        System.out.println("CD length: " + getLength());
        for (Track track : tracks) {
            track.play();
        }
    }

    @Override
    public String toString() {
        return "CD - " + getTitle()
                + " - " + getCategory()
                + " - " + artist
                + " - " + getDirector()
                + " - " + getLength() + " minutes"
                + " - Tracks: " + tracks
                + ": " + String.format("%.2f", getCost()) + " $";
    }
}
