import javax.swing.*;
import java.awt.*;

public class Popup extends JDialog {
    public Popup() {
        setTitle("Supported Functions and Operations");
        setSize(650, 400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        String functionsHtml = """
                <html><body style='font-family:sans-serif; font-size:12px;'>
                <h2 style='color:#2E8B57;'>Supported Functions</h2>
                <ul>
                    <li><b>abs</b>: absolute value</li>
                    <li><b>acos</b>: arc cosine</li>
                    <li><b>asin</b>: arc sine</li>
                    <li><b>atan</b>: arc tangent</li>
                    <li><b>cbrt</b>: cubic root</li>
                    <li><b>ceil</b>: nearest upper integer</li>
                    <li><b>cos</b>: cosine</li>
                    <li><b>cosh</b>: hyperbolic cosine</li>
                    <li><b>cot</b>: cotangent</li>
                    <li><b>coth</b>: hyperbolic cotangent</li>
                    <li><b>csc</b>: cosecant</li>
                    <li><b>csch</b>: hyperbolic cosecant</li>
                    <li><b>exp</b>: euler's number raised to the power (e^x)</li>
                    <li><b>floor</b>: nearest lower integer</li>
                    <li><b>log</b>: logarithmus naturalis (base e)</li>
                    <li><b>log2</b>: logarithm to base 2</li>
                    <li><b>log10</b>: logarithm to base 10</li>
                    <li><b>logb</b>: logarithm to base b</li>
                    <li><b>sec</b>: secant</li>
                    <li><b>sech</b>: hyperbolic secant</li>
                    <li><b>sin</b>: sine</li>
                    <li><b>sinh</b>: hyperbolic sine</li>
                    <li><b>sqrt</b>: square root</li>
                    <li><b>tan</b>: tangent</li>
                    <li><b>tanh</b>: hyperbolic tangent</li>
                    <li><b>signum</b>: signum of a value</li>
                </ul>
                </body></html>
                """;

        String operatorsHtml = """
                <html><body style='font-family:sans-serif; font-size:12px;'>
                <h2 style='color:#4682B4;'>Supported Operators</h2>
                <ul>
                    <li>Addition: <code>2 + 2</code></li>
                    <li>Subtraction: <code>2 - 2</code></li>
                    <li>Multiplication: <code>2 * 2</code></li>
                    <li>Division: <code>2 / 2</code></li>
                    <li>Exponential: <code>2 ^ 2</code></li>
                    <li>Unary Minus, Plus (Sign Operators): <code>+2 - (-2)</code></li>
                    <li>Modulo: <code>2 % 2</code></li>
                </ul>
                </body></html>
                """;

        JEditorPane functionsPane = new JEditorPane("text/html", functionsHtml);
        functionsPane.setEditable(false);
        JScrollPane functionsScroll = new JScrollPane(functionsPane);
        functionsScroll.setPreferredSize(new Dimension(320, 0));

        JEditorPane operatorsPane = new JEditorPane("text/html", operatorsHtml);
        operatorsPane.setEditable(false);
        JScrollPane operatorsScroll = new JScrollPane(operatorsPane);

        add(functionsScroll, BorderLayout.WEST);
        add(operatorsScroll, BorderLayout.CENTER);
    }
}
