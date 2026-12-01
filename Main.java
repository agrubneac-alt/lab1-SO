
import javax.swing.SwingUtilities;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TimerWindow window = new TimerWindow();
            window.setVisible(true);
        });
    }
}
