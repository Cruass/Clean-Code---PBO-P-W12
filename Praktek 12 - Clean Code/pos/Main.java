package pos;
import javax.swing.SwingUtilities;

public class Main {
    @SuppressWarnings("java:S1172")
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PointOfSalesFrame().setVisible(true));
    }
}
