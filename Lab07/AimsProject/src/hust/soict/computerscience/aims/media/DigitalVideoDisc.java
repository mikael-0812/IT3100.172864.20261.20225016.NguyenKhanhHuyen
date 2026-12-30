package hust.soict.computerscience.aims.media;

import hust.soict.computerscience.aims.exception.PlayerException;

public class DigitalVideoDisc extends Disc implements Playable {
    private static int nbDigitalVideoDiscs = 0;

    public DigitalVideoDisc(String title) {
        super(title);
        nbDigitalVideoDiscs++;
    }

    public DigitalVideoDisc(String title, String category, float cost) {
        super(title, category, cost);
        nbDigitalVideoDiscs++;
    }

    public DigitalVideoDisc(String title, String category,
                            String director, float cost) {
        super(title, category, director, cost);
        nbDigitalVideoDiscs++;
    }

    public DigitalVideoDisc(String title, String category,
                            String director, int length, float cost) {
        super(title, category, director, length, cost);
        nbDigitalVideoDiscs++;
    }

    public static int getNbDigitalVideoDiscs() {
        return nbDigitalVideoDiscs;
    }

    @Override
    public void play() throws PlayerException {
        if (getLength() <= 0) {
            String message = "DVD '" + getTitle() + "' cannot be played: length must be positive.";
            System.err.println(message);
            throw new PlayerException(message);
        }
        System.out.println("Playing DVD: " + getTitle());
        System.out.println("DVD length: " + getLength());
    }

    @Override
    public String toString() {
        return "DVD - " + getTitle()
                + " - " + getCategory()
                + " - " + getDirector()
                + " - " + getLength() + " minutes"
                + ": " + String.format("%.2f", getCost()) + " $";
    }
}
