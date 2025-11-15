package studentapp;

public class Main {
    public static void main(String[] args) {
        // Launch login window
        javax.swing.SwingUtilities.invokeLater(() -> new LoginWindow().setVisible(true));
    }
}
