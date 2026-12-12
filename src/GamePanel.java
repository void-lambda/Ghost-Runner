
import java.awt.Graphics;
import javax.swing.JPanel;

public class GamePanel extends JPanel {

    private MouseInput mouseInputs;
    private int xDelta = 0, yDelta = 0;
    
    public GamePanel() {
        mouseInputs = new MouseInput(this);
        addKeyListener(new KeyboardInputs(this));
        addMouseListener(mouseInputs);
        addMouseMotionListener(mouseInputs);
    }

    public void changeXDelta(int value) {
        this.xDelta += value;
        repaint();
    }

    public void changeYDelta(int value) {
        this.yDelta += value;
        repaint();
    }

    public void setRectPos(int x, int y) {
        this.xDelta = x;
        this.yDelta = y;
        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {

        super.paintComponent(g);

        g.fillRect(xDelta, yDelta, 200, 50);

    }
}
