
package hust.soict.computerscience.aims.media;

public abstract class Disc extends Media {
    private final int length;
    private final String director;

    public Disc(String title) {
        super(title);
        this.director = null;
        this.length = 0;
    }

    public Disc(String title, String category, float cost) {
        super(title, category, cost);
        this.director = null;
        this.length = 0;
    }

    public Disc(String title, String category,
                String director, float cost) {
        super(title, category, cost);
        this.director = director;
        this.length = 0;
    }

    public Disc(String title, String category,
                String director, int length, float cost) {
        super(title, category, cost);
        this.director = director;
        this.length = length;
    }

    public int getLength() {
        return length;
    }

    public String getDirector() {
        return director;
    }
}
