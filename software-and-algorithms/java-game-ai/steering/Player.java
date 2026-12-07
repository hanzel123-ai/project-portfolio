// Player.java
import java.awt.*;
import java.awt.event.*;

class Player {
    int x, y;
    int dx = 0;

    public Player(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void update() {
        x += dx;
    }

    public void draw(Graphics g) {
        g.setColor(Color.GREEN);
        g.fillRect(x - 10, y - 10, 20, 20);
    }

    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) dx = -5;
        if (e.getKeyCode() == KeyEvent.VK_RIGHT) dx = 5;

    }

    public void keyReleased(KeyEvent e) {
        dx = 0;
    }
}