package hust.soict.computerscience.swing;

import java.awt.BorderLayout;
import java.awt.ComponentOrientation;
import java.awt.Container;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JTextField;
import javax.swing.SwingUtilities;

@SuppressWarnings("this-escape")
public class NumberGrid extends JFrame {
    private static final long serialVersionUID = 1L;

    private final JButton[] btnNumbers = new JButton[10];
    private JButton btnDelete;
    private JButton btnReset;
    private final JTextField tfDisplay;

    public NumberGrid() {
        tfDisplay = new JTextField();
        tfDisplay.setEditable(false);
        tfDisplay.setComponentOrientation(ComponentOrientation.RIGHT_TO_LEFT);

        JPanel panelButtons = new JPanel(new GridLayout(4, 3));
        addButtons(panelButtons);

        Container contentPane = getContentPane();
        contentPane.setLayout(new BorderLayout());
        contentPane.add(tfDisplay, BorderLayout.NORTH);
        contentPane.add(panelButtons, BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setTitle("Number Grid");
        setSize(200, 200);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void addButtons(JPanel panelButtons) {
        ButtonListener buttonListener = new ButtonListener();
        for (int i = 1; i <= 9; i++) {
            btnNumbers[i] = new JButton(Integer.toString(i));
            panelButtons.add(btnNumbers[i]);
            btnNumbers[i].addActionListener(buttonListener);
        }

        btnDelete = new JButton("DEL");
        panelButtons.add(btnDelete);
        btnDelete.addActionListener(buttonListener);

        btnNumbers[0] = new JButton("0");
        panelButtons.add(btnNumbers[0]);
        btnNumbers[0].addActionListener(buttonListener);

        btnReset = new JButton("C");
        panelButtons.add(btnReset);
        btnReset.addActionListener(buttonListener);
    }

    public static String updateDisplay(String currentText, String command) {
        String current = currentText == null ? "" : currentText;
        if (command != null && command.matches("[0-9]")) {
            return current + command;
        }
        if ("DEL".equals(command)) {
            if (current.isEmpty()) {
                return current;
            }
            return current.substring(0, current.length() - 1);
        }
        if ("C".equals(command)) {
            return "";
        }
        return current;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(NumberGrid::new);
    }

    private class ButtonListener implements ActionListener {
        @Override
        public void actionPerformed(ActionEvent event) {
            String button = event.getActionCommand();
            tfDisplay.setText(updateDisplay(tfDisplay.getText(), button));
        }
    }
}
