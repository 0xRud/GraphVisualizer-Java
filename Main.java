import java.awt.*;
import javax.swing.*;

public class Main extends JFrame {
    public Main() {
        setTitle("Grapher application");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());
        add(new Panel(), BorderLayout.CENTER);
        add(new PanelText(), BorderLayout.SOUTH);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                Main frame = new Main();
                frame.setVisible(true);
            }

        });
    }
}
// TODO : DONT FORGET TO ADD THE PANEL