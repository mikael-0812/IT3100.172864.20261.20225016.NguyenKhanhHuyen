
package hust.soict.computerscience.garbage;

import java.io.FileInputStream;
import java.io.IOException;

public class NoGarbage {
    public static void main(String[] args) throws IOException {
        long start = System.currentTimeMillis();

        StringBuffer content = new StringBuffer();

        try (FileInputStream input = new FileInputStream("test.txt")) {
            int c;

            while ((c = input.read()) != -1) {
                content.append((char) c);
            }
        }

        System.out.println("Length: " + content.length());
        System.out.println("Time: "
                + (System.currentTimeMillis() - start) + " ms");
    }
}
