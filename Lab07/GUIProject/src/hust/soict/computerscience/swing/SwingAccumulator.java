package hust.soict.computerscience.swing;

import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

@SuppressWarnings("this-escape")
public class SwingAccumulator extends JFrame {
    private static final long serialVersionUID = 1L;

    private final JTextField tfInput;
    private final JTextField tfOutput;
    private int sum;

    public SwingAccumulator() {
        Container contentPane = getContentPane();
        contentPane.setLayout(new GridLayout(2, 2));

        contentPane.add(new JLabel("Enter an Integer: "));
        tfInput = new JTextField(10);
        contentPane.add(tfInput);
        tfInput.addActionListener(new TFInputListener());

        contentPane.add(new JLabel("The Accumulated Sum is: "));
        tfOutput = new JTextField(10);
        tfOutput.setEditable(false);
        tfOutput.setText("0");
        contentPane.add(tfOutput);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Swing Accumulator");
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
        SwingUtilities.invokeLater(SwingAccumulator::new);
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
                JOptionPane.showMessageDialog(
                        SwingAccumulator.this,
                        "Please enter a valid integer within the supported range.",
                        "Invalid input",
                        JOptionPane.ERROR_MESSAGE);
                tfInput.selectAll();
                tfInput.requestFocusInWindow();
            }
        }
    }
}
