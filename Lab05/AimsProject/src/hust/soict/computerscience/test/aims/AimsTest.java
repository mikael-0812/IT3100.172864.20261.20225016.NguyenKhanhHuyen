package hust.soict.computerscience.test.aims;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import hust.soict.computerscience.aims.Aims;
import hust.soict.computerscience.aims.cart.Cart;
import hust.soict.computerscience.aims.media.DigitalVideoDisc;
import hust.soict.computerscience.aims.store.Store;

public class AimsTest {
    public static void main(String[] args) {
        Store store = new Store();
        DigitalVideoDisc dvd = new DigitalVideoDisc(
                "Demo DVD", "Film", "Demo Director", 90, 10.00f);
        store.addMedia(dvd);

        String input = String.join("\n",
                "invalid",
                "1",
                "1",
                "Demo DVD",
                "1",
                "2",
                "0",
                "4",
                "1",
                "1",
                Integer.toString(dvd.getId()),
                "2",
                "1",
                "4",
                "Demo DVD",
                "0",
                "0",
                "2",
                "1",
                "1",
                "New Book",
                "Education",
                "10.5",
                "Author One",
                "",
                "Some content words",
                "2",
                "New Book",
                "0",
                "3",
                "5",
                "0",
                "0") + "\n";

        PrintStream originalOutput = System.out;
        ByteArrayOutputStream outputBytes = new ByteArrayOutputStream();
        try {
            System.setOut(new PrintStream(outputBytes, true, StandardCharsets.UTF_8));
            Aims aims = new Aims(store, new Cart(), new Scanner(input));
            aims.run();
        } finally {
            System.setOut(originalOutput);
        }

        String output = outputBytes.toString(StandardCharsets.UTF_8);
        assert output.contains("Please enter a valid number.");
        assert output.contains("Playing DVD: Demo DVD");
        assert output.contains("The cart has been sorted by title and cost.");
        assert output.contains("An order has been created. The cart is now empty.");
        assert output.contains("Goodbye!");
        assert store.findByTitle("New Book") == null;

        System.out.println("AimsTest passed.");
    }
}
