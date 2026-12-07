// Projectile.java
import java.awt.*;

class Projectile {
    int x, y;

    public Projectile(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void update() {
        y -= 10;
    }

    public void draw(Graphics g) {
        g.setColor(Color.YELLOW);
        g.fillRect(x - 2, y - 10, 4, 10);
    }
}
