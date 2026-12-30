package hust.soict.computerscience.aims;

import hust.soict.computerscience.aims.exception.PlayerException;

import java.util.List;
import java.util.Scanner;

import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.Book;
import hust.soict.computerscience.aims.media.CompactDisc;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.media.Media;
import hust.soict.computerscience.aims.media.Playable;
import hust.soict.computerscience.aims.media.Track;
import hust.soict.computerscience.aims.store.Store;

public class Aims {
    private final Store store;
    private final Cart cart;
    private final Scanner scanner;

    public Aims(Store store, Cart cart, Scanner scanner) {
        this.store = store;
        this.cart = cart;
        this.scanner = scanner;
    }

    public static void main(String[] args) {
        Store store = createDefaultStore();
        Aims aims = new Aims(store, new Cart(), new Scanner(System.in));
        aims.run();
    }

    public static Store createDefaultStore() {
        Store store = new Store();

        DigitalVideoDisc lionKing = new DigitalVideoDisc(
                "The Lion King", "Animation", "Roger Allers", 87, 19.95f);

        CompactDisc greatestHits = new CompactDisc(
                "Greatest Hits", "Music", "Studio Director", "Various Artists", 24.95f);
        greatestHits.addTrack(new Track("Opening Song", 4));
        greatestHits.addTrack(new Track("Final Song", 5));

        Book effectiveJava = new Book("Effective Java", "Programming", 39.95f);
        effectiveJava.addAuthor("Joshua Bloch");
        effectiveJava.setContent("Practical guidance for writing effective Java programs");

        store.addMedia(lionKing);
        store.addMedia(greatestHits);
        store.addMedia(effectiveJava);
        return store;
    }

    public void run() {
        try {
            runMenu();
        } catch (java.util.NoSuchElementException end) {
            System.err.println("Input ended. Incomplete operation cancelled.");
        }
    }

    private void runMenu() {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = readChoice(0, 3);
            switch (choice) {
                case 1:
                    viewStore();
                    break;
                case 2:
                    updateStore();
                    break;
                case 3:
                    viewCart();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    break;
            }
        }
        System.out.println("Goodbye!");
    }

    public static void showMenu() {
        System.out.println("AIMS:");
        System.out.println("--------------------------------");
        System.out.println("1. View store");
        System.out.println("2. Update store");
        System.out.println("3. See current cart");
        System.out.println("0. Exit");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3");
    }

    public static void storeMenu() {
        System.out.println("Options:");
        System.out.println("--------------------------------");
        System.out.println("1. See a media's details");
        System.out.println("2. Add a media to cart");
        System.out.println("3. Play a media");
        System.out.println("4. See current cart");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4");
    }

    public static void mediaDetailsMenu() {
        System.out.println("Options:");
        System.out.println("--------------------------------");
        System.out.println("1. Add to cart");
        System.out.println("2. Play");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2");
    }

    public static void cartMenu() {
        System.out.println("Options:");
        System.out.println("--------------------------------");
        System.out.println("1. Filter media in cart");
        System.out.println("2. Sort media in cart");
        System.out.println("3. Remove media from cart");
        System.out.println("4. Play a media");
        System.out.println("5. Place order");
        System.out.println("0. Back");
        System.out.println("--------------------------------");
        System.out.println("Please choose a number: 0-1-2-3-4-5");
    }

    private void viewStore() {
        boolean viewing = true;
        while (viewing) {
            store.printStore();
            storeMenu();
            int choice = readChoice(0, 4);
            switch (choice) {
                case 1:
                    seeMediaDetails();
                    break;
                case 2:
                    addMediaFromStoreToCart();
                    break;
                case 3:
                    playMediaFromStore();
                    break;
                case 4:
                    viewCart();
                    break;
                case 0:
                    viewing = false;
                    break;
                default:
                    break;
            }
        }
    }

    private void seeMediaDetails() {
        Media media = requestMediaFromStore();
        if (media == null) {
            return;
        }
        System.out.println(media);
        boolean viewing = true;
        while (viewing) {
            mediaDetailsMenu();
            int choice = readChoice(0, 2);
            switch (choice) {
                case 1:
                    cart.addMedia(media);
                    System.out.println("Current cart size: " + cart.size());
                    break;
                case 2:
                    playMedia(media);
                    break;
                case 0:
                    viewing = false;
                    break;
                default:
                    break;
            }
        }
    }

    private void addMediaFromStoreToCart() {
        Media media = requestMediaFromStore();
        if (media != null) {
            cart.addMedia(media);
            System.out.println("Current cart size: " + cart.size());
        }
    }

    private void playMediaFromStore() {
        Media media = requestMediaFromStore();
        if (media != null) {
            playMedia(media);
        }
    }

    private Media requestMediaFromStore() {
        String title = readRequiredLine("Enter the media title: ");
        Media media = chooseMedia(store.getItemsInStore(), title);
        if (media == null) {
            System.out.println("The media was not found in the store.");
        }
        return media;
    }

    private void viewCart() {
        boolean viewing = true;
        while (viewing) {
            cart.printCart();
            cartMenu();
            int choice = readChoice(0, 5);
            switch (choice) {
                case 1:
                    filterCart();
                    break;
                case 2:
                    sortCart();
                    break;
                case 3:
                    removeMediaFromCart();
                    break;
                case 4:
                    playMediaFromCart();
                    break;
                case 5:
                    placeOrder();
                    break;
                case 0:
                    viewing = false;
                    break;
                default:
                    break;
            }
        }
    }

    private void filterCart() {
        System.out.println("1. Filter by ID");
        System.out.println("2. Filter by title");
        System.out.println("0. Back");
        int choice = readChoice(0, 2);
        if (choice == 1) {
            int id = readInteger("Enter the media ID: ", 1);
            cart.searchById(id);
        } else if (choice == 2) {
            String title = readRequiredLine("Enter all or part of the title: ");
            cart.searchByTitle(title);
        }
    }

    private void sortCart() {
        System.out.println("1. Sort by title, then decreasing cost");
        System.out.println("2. Sort by decreasing cost, then title");
        System.out.println("0. Back");
        int choice = readChoice(0, 2);
        if (choice == 1) {
            cart.sortByTitleCost();
            System.out.println("The cart has been sorted by title and cost.");
        } else if (choice == 2) {
            cart.sortByCostTitle();
            System.out.println("The cart has been sorted by cost and title.");
        }
    }

    private void removeMediaFromCart() {
        String title = readRequiredLine("Enter the media title: ");
        Media media = findCartMediaByExactTitle(title);
        if (media == null) {
            System.out.println("The media was not found in the cart.");
        } else {
            cart.removeMedia(media);
        }
    }

    private void playMediaFromCart() {
        String title = readRequiredLine("Enter the media title: ");
        Media media = findCartMediaByExactTitle(title);
        if (media == null) {
            System.out.println("The media was not found in the cart.");
        } else {
            playMedia(media);
        }
    }

    private Media findCartMediaByExactTitle(String title) {
        return chooseMedia(cart.getItemsOrdered(), title);
    }

    private Media chooseMedia(List<Media> items, String title) {
        List<Media> matches = items.stream()
                .filter(item -> item.getTitle().equalsIgnoreCase(title)).toList();
        if (matches.size() <= 1) {
            return matches.isEmpty() ? null : matches.getFirst();
        }
        for (Media item : matches) {
            System.out.println(item.getId() + ". " + item);
        }
        int id = readInteger("Several matches. Enter media ID: ", 1);
        for (Media media : matches) {
            if (media.getId() == id) {
                return media;
            }
        }
        return null;
    }

    private void placeOrder() {
        if (cart.isEmpty()) {
            System.out.println("The cart is empty. No order was created.");
            return;
        }
        cart.clear();
        System.out.println("An order has been created. The cart is now empty.");
    }

    private void updateStore() {
        boolean updating = true;
        while (updating) {
            System.out.println("Update store:");
            System.out.println("1. Add media");
            System.out.println("2. Remove media");
            System.out.println("0. Back");
            int choice = readChoice(0, 2);
            if (choice == 1) {
                Media media = createMediaFromInput();
                if (media != null) {
                    store.addMedia(media);
                }
            } else if (choice == 2) {
                Media media = requestMediaFromStore();
                if (media != null) {
                    store.removeMedia(media);
                }
            } else {
                updating = false;
            }
        }
    }

    private Media createMediaFromInput() {
        System.out.println("Media type:");
        System.out.println("1. Book");
        System.out.println("2. Compact Disc");
        System.out.println("3. Digital Video Disc");
        System.out.println("0. Cancel");
        int type = readChoice(0, 3);
        if (type == 0) {
            return null;
        }

        String title = readRequiredLine("Title: ");
        String category = readRequiredLine("Category: ");
        float cost = readFloat("Cost: ", 0);

        if (type == 1) {
            Book book = new Book(title, category, cost);
            System.out.println("Enter authors one per line. Enter a blank line to finish:");
            while (true) {
                String author = scanner.nextLine().trim();
                if (author.isEmpty()) {
                    break;
                }
                if (!book.addAuthor(author)) {
                    System.out.println("Author already listed.");
                }
            }
            System.out.print("Content: ");
            book.setContent(scanner.nextLine());
            return book;
        }

        String director = readRequiredLine("Director: ");
        if (type == 2) {
            String artist = readRequiredLine("Artist: ");
            CompactDisc compactDisc = new CompactDisc(
                    title, category, director, artist, cost);
            int numberOfTracks = readInteger("Number of tracks: ", 0);
            for (int i = 0; i < numberOfTracks; i++) {
                String trackTitle = readRequiredLine("Track " + (i + 1) + " title: ");
                int trackLength = readInteger("Track length: ", 0);
                compactDisc.addTrack(new Track(trackTitle, trackLength));
            }
            return compactDisc;
        }

        int length = readInteger("DVD length: ", 0);
        return new DigitalVideoDisc(title, category, director, length, cost);
    }

    private void playMedia(Media media) {
        if (media instanceof Playable) {
            try {
                ((Playable) media).play();
            } catch (PlayerException error) {
                System.err.println(error.getMessage());
            }
        } else {
            System.out.println("This media type cannot be played.");
        }
    }

    private int readChoice(int minimum, int maximum) {
        while (true) {
            if (!scanner.hasNextLine()) {
                return 0;
            }
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= minimum && value <= maximum) {
                    return value;
                }
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
                continue;
            }
            System.out.println("Please choose a number from "
                    + minimum + " to " + maximum + ".");
        }
    }

    private int readInteger(String prompt, int minimum) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value >= minimum) {
                    return value;
                }
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid integer.");
                continue;
            }
            System.out.println("The value must be at least " + minimum + ".");
        }
    }

    private float readFloat(String prompt, float minimum) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                float value = Float.parseFloat(input);
                if (Float.isFinite(value) && value >= minimum) {
                    return value;
                }
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a valid number.");
                continue;
            }
            System.out.println("The value must be at least " + minimum + ".");
        }
    }

    private String readRequiredLine(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("This value cannot be empty.");
        }
    }
}
