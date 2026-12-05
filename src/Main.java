
import javax.swing.JFrame;

public class Main {
    public static void main(String[] args) {
        
    }

    public static void createWindow() {

        JFrame window = new JFrame("Platformer");

        window.setComponentPane(new GamePanel());
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        window.setResizable(false);
        window.pack();
        
        window.setVisible(true);

    }
}
