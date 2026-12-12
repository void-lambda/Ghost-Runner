
import javax.swing.JFrame;

public class GameWindow {
    
    // New Window
    private JFrame window;

    public GameWindow(GamePanel gamePanel) {

        // Creating a window
        window = new JFrame("Ghost Runner");
        window.setSize(400, 400);
        window.setLocationRelativeTo(null);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);

        window.add(gamePanel);

        window.setVisible(true);
    }
}
