import java.awt.*;
import javax.swing.*;

public class Panel extends JPanel {
    public static final int width = 800;
    public static final int height = 600;
    public static final int gridSize = 38;

    PanelText panelText = new PanelText();

    public Panel(PanelText panelText) {
        setLayout(null);
    }

    public void drawGrid(Graphics g) {
        g.setColor(Color.DARK_GRAY);
        Graphics2D g2 = (Graphics2D) g;
        Stroke originalStroke = g2.getStroke();
        g2.setStroke(new BasicStroke(1)); // thin lines

        // Vertical grid lines
        for (int x = 0; x <= width; x += gridSize) {
            g2.drawLine(x, 0, x, height);
        }

        // Horizontal grid lines
        for (int y = 0; y <= height; y += gridSize) {
            g2.drawLine(0, y, width, y);
        }

        g2.setStroke(originalStroke);
    }

    public void drawAxes(Graphics g) {
        g.setColor(Color.DARK_GRAY);
        Graphics2D g2 = (Graphics2D) g;

        Stroke originalStroke = g2.getStroke();
        g2.setStroke(new BasicStroke(3)); // thicker axes

        int centerX = width / 2;
        int centerY = height / 2;

        // Draw X-axis line
        g2.drawLine(0, centerY, width, centerY);
        // Draw Y-axis line
        g2.drawLine(centerX, 0, centerX, height);

        // Draw small ticks at ends of axes (5px length)
        int tickSize = 5;

        // X-axis ticks (vertical lines) at both ends
        g2.drawLine(0, centerY - tickSize, 0, centerY + tickSize);
        g2.drawLine(width, centerY - tickSize, width, centerY + tickSize);

        // Y-axis ticks (horizontal lines) at both ends
        g2.drawLine(centerX - tickSize, 0, centerX + tickSize, 0);
        g2.drawLine(centerX - tickSize, height, centerX + tickSize, height);

        g2.setStroke(originalStroke);
    }

    public void drawAxisNumbers(Graphics g) {
        g.setColor(Color.DARK_GRAY);
        Graphics2D g2 = (Graphics2D) g;

        Font originalFont = g.getFont();
        Font boldFont = originalFont.deriveFont(Font.BOLD, 12f);
        g2.setFont(boldFont);

        int centerX = width / 2;
        int centerY = height / 2;

        // Horizontal numbers (X axis)
        for (int x = 0; x <= width; x += gridSize) {
            int value = (x - centerX) / gridSize; // grid unit relative to center
            if (value == 0)
                continue; // skip origin label here (optional)

            String label = Integer.toString(value);
            int strWidth = g2.getFontMetrics().stringWidth(label);
            // Draw below the axis line, small offset (e.g. +15 pixels)
            g2.drawString(label, x - strWidth / 2, centerY + 15);
        }

        // Vertical numbers (Y axis)
        for (int y = 0; y <= height; y += gridSize) {
            int value = (centerY - y) / gridSize; // note inversion: y decreases upwards
            if (value == 0)
                continue;

            String label = Integer.toString(value);
            int strWidth = g2.getFontMetrics().stringWidth(label);
            // Draw left of the axis, small offset (e.g. -20 pixels)
            g2.drawString(label, centerX - 20 - strWidth, y + 5);
        }

        // Draw origin label "0"
        g2.drawString("0", centerX - 10, centerY + 15);

        g2.setFont(originalFont);
    }

}

    public void drawExpression(Graphics g, String expression) {

        // first we clean up the panel

        // This method will handle drawing the expression on the panel
        // For now, we can just print the expression to the console
        for(int i = 0 , i < Panel.width; i++){
            // new coordinate is (x , f(x) + height/2)
    public void drawExpression(Graphics g, String expression) {
        for (int i = 0; i < Panel.width; i++) {
            // Set x in parser (assuming x corresponds to pixel i)
            panelText.getParser().setVariable("x", i);

            Double y = panelText.getParser().evaluate();
            if (y == null || y.isNaN() || y.isInfinite()) {
                continue; // skip invalid points
            }

            // Draw point at (i, y + height/2)
            g.fillRect(i, (int) (y + Panel.height / 2), 1, 1);
        }
    }

    }
    // we need a linear transformation here to draw the pixel
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

    }

}