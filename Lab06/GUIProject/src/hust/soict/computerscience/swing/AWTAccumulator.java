package hust.soict.computerscience.swing;

import java.awt.EventQueue;
import java.awt.Frame;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.TextField;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

@SuppressWarnings("this-escape")
public class AWTAccumulator extends Frame {
    private static final long serialVersionUID = 1L;

    private final TextField tfInput;
    private final TextField tfOutput;
    private int sum;

    public AWTAccumulator() {
        setLayout(new GridLayout(2, 2));

        add(new Label("Enter an Integer: "));
        tfInput = new TextField(10);
        add(tfInput);
        tfInput.addActionListener(new TFInputListener());

        add(new Label("The Accumulated Sum is: "));
        tfOutput = new TextField(10);
        tfOutput.setEditable(false);
        tfOutput.setText("0");
        add(tfOutput);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent event) {
                dispose();
            }
        });
        setTitle("AWT Accumulator");
        setSize(350, 120);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static int parseInteger(String text) {
        if (text == null || text.isBlank()) {
            throw new IllegalArgumentException("Please enter an integer.");
        }
        try {
            return Integer.parseInt(text.trim());
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException("Please enter a valid integer.");
        }
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(AWTAccumulator::new);
    }

    private class TFInputListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {
            try {
                int numberIn = parseInteger(tfInput.getText());
                sum = Math.addExact(sum, numberIn);
                tfInput.setText("");
                tfOutput.setText(Integer.toString(sum));
            } catch (IllegalArgumentException | ArithmeticException exception) {
                tfOutput.setText("Invalid integer");
                tfInput.selectAll();
            }
        }
    }
}
