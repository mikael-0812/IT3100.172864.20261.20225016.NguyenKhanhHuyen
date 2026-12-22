package hust.soict.computerscience.swing;

public class SwingExercisesTest {
    public static void main(String[] args) {
        assert AWTAccumulator.parseInteger(" 12 ") == 12;
        assert SwingAccumulator.parseInteger("-5") == -5;

        boolean invalidAwtInputRejected = false;
        try {
            AWTAccumulator.parseInteger("abc");
        } catch (IllegalArgumentException exception) {
            invalidAwtInputRejected = true;
        }
        assert invalidAwtInputRejected;

        boolean emptySwingInputRejected = false;
        try {
            SwingAccumulator.parseInteger(" ");
        } catch (IllegalArgumentException exception) {
            emptySwingInputRejected = true;
        }
        assert emptySwingInputRejected;

        String display = "";
        display = NumberGrid.updateDisplay(display, "1");
        display = NumberGrid.updateDisplay(display, "0");
        display = NumberGrid.updateDisplay(display, "5");
        assert display.equals("105");
        display = NumberGrid.updateDisplay(display, "DEL");
        assert display.equals("10");
        display = NumberGrid.updateDisplay(display, "C");
        assert display.isEmpty();
        assert NumberGrid.updateDisplay("", "DEL").isEmpty();
        assert NumberGrid.updateDisplay("7", "UNKNOWN").equals("7");

        System.out.println("SwingExercisesTest passed.");
    }
}
