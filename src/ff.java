import javax.swing.*;
import java.awt.event.*;

public class ff {

    public static void main(String[] args) {
        // Create JFrame
        JFrame frame = new JFrame("Integer Validation");
        frame.setSize(400, 200);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(null);
        
        // Create JTextField
        JTextField textField = new JTextField();
        textField.setBounds(50, 50, 200, 30);
        frame.add(textField);
        
        // Add KeyListener to JTextField for validation
        textField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyReleased(KeyEvent e) {
                String text = textField.getText();
                try {
                    // Try to parse the text as an integer
                    Integer.parseInt(text);
                } catch (NumberFormatException ex) {
                    // Show error message if input is not an integer
                    JOptionPane.showMessageDialog(frame, "Please enter a valid integer!", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                    // Clear the text field
                    textField.setText("");
                }
            }
        });

        // Set the frame visible
        frame.setVisible(true);
    }
}
