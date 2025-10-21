package socialMedia_GroupProject_Final;
import javax.swing.*;
import java.awt.event.*;

public class ButtonHandler implements ActionListener {
    private JTextField sourceText;
    private JTextArea destinationText;
    
    // constructor
    public ButtonHandler(JTextField textField, JTextArea textArea) {
       sourceText = textField;
       destinationText = textArea;
    }
    
    @Override
    public void actionPerformed(ActionEvent e) {  
        // get text from source text field
        String src = sourceText.getText();
        
        // append text into destination text area 
        destinationText.append(src + "\n");
    }  
}
