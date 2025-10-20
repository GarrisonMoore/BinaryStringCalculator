/** Binary String Calculator - By Garrison Moore

 *  This program loads a GUI that allows the user to enter an 8-bit binary string and calculate the decimal value.
 *  GUI shows 9 textFields; 8 textFields for each bit of the binary string, and 1 result textField.
 *  GUI has a calculate button that calculates the decimal value of the binary string.
 *  GUI has a clear button that resets the GUI to its initial state.
 */


import javax.swing.*;
import javax.swing.text.AbstractDocument;
import javax.swing.text.BadLocationException;
import javax.swing.text.DocumentFilter;
import java.awt.*;
import java.util.ArrayList;
import javax.swing.text.AttributeSet;
import java.awt.event.KeyEvent;

public class GUI {

    // An array to store binary entries
    protected static ArrayList<String> textEntries = new ArrayList<String>();

    public static void main(String[] args) {

        ImageIcon matrix = new ImageIcon("src/BinaryMatrix.png");

        // A non-editable text field to show the result of the binary calculation
        JTextField resultField = new JTextField(15);
        resultField.setBorder(BorderFactory.createLineBorder(Color.BLACK, 1));
        resultField.setPreferredSize(new Dimension(150, 25));
        resultField.setHorizontalAlignment(JTextField.CENTER);
        resultField.setEditable(false);

        // Creating 8 textField boxes, one for each bit of the binary string
        // Also adding them to the textEntries array when filled
        // Also calling attachOneCharAutoAdvance on each textField.
        JTextField textField0 = new JTextField(1);
        textField0.setHorizontalAlignment(JTextField.CENTER);
        attachOneCharAutoAdvance(textField0);
        textField0.addActionListener(e -> {
            textEntries.add(textField0.getText());
        });
        JTextField textField1 = new JTextField(1);
        attachOneCharAutoAdvance(textField1);
        textField1.setHorizontalAlignment(JTextField.CENTER);
        textField1.addActionListener(e -> {
            textEntries.add(textField1.getText());
        });
        JTextField textField2 = new JTextField(1);
        attachOneCharAutoAdvance(textField2);
        textField2.setHorizontalAlignment(JTextField.CENTER);
        textField2.addActionListener(e -> {
            textEntries.add(textField2.getText());
        });
        JTextField textField3 = new JTextField(1);
        attachOneCharAutoAdvance(textField3);
        textField3.setHorizontalAlignment(JTextField.CENTER);
        textField3.addActionListener(e -> {
            textEntries.add(textField3.getText());
        });
        JTextField textField4 = new JTextField(1);
        attachOneCharAutoAdvance(textField4);
        textField4.setHorizontalAlignment(JTextField.CENTER);
        textField4.addActionListener(e -> {
            textEntries.add(textField4.getText());
        });
        JTextField textField5 = new JTextField(1);
        attachOneCharAutoAdvance(textField5);
        textField5.setHorizontalAlignment(JTextField.CENTER);
        textField5.addActionListener(e -> {
            textEntries.add(textField5.getText());
        });
        JTextField textField6 = new JTextField(1);
        attachOneCharAutoAdvance(textField6);
        textField6.setHorizontalAlignment(JTextField.CENTER);
        textField6.addActionListener(e -> {
            textEntries.add(textField6.getText());
        });
        JTextField textField7 = new JTextField(1);
        attachOneCharAutoAdvance(textField7);
        textField7.setHorizontalAlignment(JTextField.CENTER);
        textField7.addActionListener(e -> {
            textEntries.add(textField7.getText());
        });

        // A clear button, removes all text from the text fields and the arrayList
        JButton clearButton = new JButton("CLEAR");
        clearButton.addActionListener(e -> {
            textField0.setText("");
            textField1.setText("");
            textField2.setText("");
            textField3.setText("");
            textField4.setText("");
            textField5.setText("");
            textField6.setText("");
            textField7.setText("");
            resultField.setText("");

            textEntries.clear();
        });

        // A button to calculate the binary string
        JButton calcButton = new JButton("CALCULATE");
        calcButton.addActionListener(e -> {
            // Using a StringBuilder to build a single binary string
            StringBuilder bin = new StringBuilder();
            // Using a string list to hold the 8 binary entries
            String[] bits = {
                    textField0.getText(), textField1.getText(), textField2.getText(), textField3.getText(),
                    textField4.getText(), textField5.getText(), textField6.getText(), textField7.getText()
            };

            // This will loop through the string list and append the binary value to the StringBuilder
            for (String bit : bits) {
                // If the bit is not empty, append a 1 to the StrinBuilder, else append a 0.
                char c = (bit != null && !bit.isEmpty() && bit.charAt(0) == '1') ? '1' : '0';
                bin.append(c);
            }
            // Call BinaryCalculatory.binaryToInt method to do the actual conversion
            try {
                // Convert the StringBuilder binary string to an int value
                int value = BinaryCalculator.binaryToInt(bin.toString());
                // Display the result in the resultField text field
                resultField.setText(String.valueOf(value));
            } catch (IllegalArgumentException ex) {
                resultField.setText("ERROR");
            }
        });


        // A panel to hold the text fields and buttons
        JPanel textPanel = new JPanel();
        textPanel.setLayout(new GridLayout(1, 8));
        textPanel.setPreferredSize(new Dimension(350, 50));
        //textPanel.setSize(100, 100);
        //textPanel.setBorder(BorderFactory.createEmptyBorder(100, 10, 100, 10));
        textPanel.add(textField0);
        textPanel.add(textField1);
        textPanel.add(textField2);
        textPanel.add(textField3);
        textPanel.add(textField4);
        textPanel.add(textField5);
        textPanel.add(textField6);
        textPanel.add(textField7);

        // A panel to hold a background image, could not get this to work.
        JPanel imagePanel = new JPanel();
        imagePanel.setLayout(new BorderLayout());
        imagePanel.add(new JLabel(matrix), BorderLayout.CENTER);

        // Creating the main frame
        JFrame frame = new JFrame("Binary String  Calculator");
        // Setting the icon image to a binary/ matrix theme
        frame.setIconImage(matrix.getImage());
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Putting all the elements together in a wrapper panel for easier layout management
        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.CENTER));
        wrapper.add(textPanel);
        wrapper.add(calcButton);
        wrapper.add(clearButton);
        wrapper.add(resultField);

        // Adding the wrapper panel with all elements to the frame
        frame.add(wrapper, BorderLayout.CENTER);
        // Set elements to their preferred sizes
        frame.getContentPane().getPreferredSize();
        frame.setSize(390, 130);
        // Center the frame on the screen
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }

    /** AI heavily influenced this method.
     * I had no idea how I could limit the textField to 1 character,
     * I didn't know how to make it move focus to the next field automatically.
     * Or how to limit the textField to only 0 or 1.
     * I asked AI how it could be done, and it provided me this method. This seems like the best way.
     * I asked AI to explain this method to me in detail, so I can understand.
     * I commented within the method my explanation of what the code does.
     */

    // Method intended to limit the textField to 1 character, only allow 0 or 1, move focus to the next field
    private static void attachOneCharAutoAdvance(JTextField field) {
        // Using a DocumentFilter to limit the text field to 1 character
        ((AbstractDocument) field.getDocument()).setDocumentFilter(new DocumentFilter() {
            // Overriding the insertString method to allow only 0 or 1 characters
            @Override
            public void insertString(FilterBypass fb, int offset, String string, AttributeSet attr) throws BadLocationException, BadLocationException {
                if (string == null || string.isEmpty()) return;
                // Only accept the first character of a string
                String ch = String.valueOf(string.charAt(0));
                // Allow only 0 or 1, and play beep sound if invalid
                if (!("0".equals(ch) || "1".equals(ch))) {
                    Toolkit.getDefaultToolkit().beep();
                    return;
                }
                // If the field already has text, replace it with the new character
                if (fb.getDocument().getLength() >= 1) {
                    fb.replace(0, fb.getDocument().getLength(), ch, attr);
                // Else insert the character at the beginning of the field
                } else {
                    fb.insertString(0, ch, attr);
                }
                // Move focus to the next field
                SwingUtilities.invokeLater(field::transferFocus);
            }

            // Overriding the replace method to allow only 0 or 1 characters
            @Override
            public void replace(FilterBypass fb, int offset, int length, String text, AttributeSet attrs) throws BadLocationException {
                if (text == null) text = "";
                // Only accept the first character of a string
                String ch = text.isEmpty() ? "" : String.valueOf(text.charAt(0));
                // Only Allow 0 or 1, and play beep sound if invalid
                if (!ch.isEmpty() && !("0".equals(ch) || "1".equals(ch))) {
                    Toolkit.getDefaultToolkit().beep();
                    return;
                }
                // Replace text in the field with a new character
                fb.replace(0, fb.getDocument().getLength(), ch, attrs);

                // If the field is not empty, move focus to the next field
                if (!ch.isEmpty()) {
                    SwingUtilities.invokeLater(field::transferFocus);
                }
            }
            @Override
            public void remove(FilterBypass fb, int offset, int length) throws BadLocationException {
                super.remove(fb, offset, length);
            }
        });

        field.setColumns(1);
        field.setHorizontalAlignment(JTextField.CENTER);
    }
}

