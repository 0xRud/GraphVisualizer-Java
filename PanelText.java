import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;


public class PanelText extends JPanel implements ActionListener {
    JTextField textField;
    JButton button;
    Parser parser = new Parser();

    public PanelText() {
        // we need to add a text field
        setLayout(new BorderLayout());
        setBackground(Color.DARK_GRAY);
        // todo : add the setup function here
        setupTextField(textField);
        setupButton(button);
        add(textField, BorderLayout.CENTER);
        add(button, BorderLayout.EAST);
    }

    // text field has a border , has default text as enter expression and is white
    public void passExperssion(Parser parser) {
        // we need to pass the expression to the parser
    }

    public void setupButton(JButton button) {
        button = new JButton("Supported Functions");
        button.setFocusable(false);
        button.setBackground(new Color(70, 130, 180)); // SteelBlue color
        button.addActionListener(e -> {
            Popup popup = new Popup();
            popup.setVisible(true);
            popup.setVisible(true);
        });

    }

    public void setupTextField(JTextField textfield) {
        textField = new JTextField("Enter expression");
        setBackground(Color.WHITE);
        textField.setForeground(Color.BLACK);
        textField.setBorder(BorderFactory.createLineBorder(Color.GRAY, 1));

    }

    @Override
    public void actionPerformed(ActionEvent e) {
        // handle the action event
        String expression;
        expression = textField.getText();
        parser.setText(expression);

    }

    public Parser getParser() {
        return this.parser;
    }

    // pass the expression to the parser
    // parser.parse(expression);

}
