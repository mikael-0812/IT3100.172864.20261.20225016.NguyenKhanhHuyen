
package hust.soict.computerscience.garbage;

public class ConcatenationInLoops {
    public static void main(String[] args) {
        int n = 100000;

        long start = System.currentTimeMillis();

        String str = "";
        for (int i = 0; i < n; i++) {
            str += "a";
        }

        System.out.println("String: "
                + (System.currentTimeMillis() - start) + " ms");

        start = System.currentTimeMillis();

        StringBuffer buffer = new StringBuffer();
        for (int i = 0; i < n; i++) {
            buffer.append("a");
        }

        System.out.println("StringBuffer: "
                + (System.currentTimeMillis() - start) + " ms");

        start = System.currentTimeMillis();

        StringBuilder builder = new StringBuilder();
        for (int i = 0; i < n; i++) {
            builder.append("a");
        }

        System.out.println("StringBuilder: "
                + (System.currentTimeMillis() - start) + " ms");
    }
}
