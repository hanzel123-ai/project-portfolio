// Enemy.java
import java.awt.*;

class Enemy {
    double x, y;
    Vector2D velocity;
    Vector2D formationTarget;
    public Enemy(double x, double y) {
        this.x = x;
        this.y = y;
        this.velocity = new Vector2D();
        this.formationTarget = new Vector2D(x, y);
    }

    public void update(Player player) {
        Vector2D target = new Vector2D(player.x, player.y);
        Vector2D current = new Vector2D(x, y);
        Vector2D steer = SteeringBehaviours.seek(current, target);
        velocity = velocity.add(steer).limit(2);
        x += velocity.x;
        y += velocity.y;
    }
    public void setFormationTarget(double tx, double ty) {
        this.formationTarget = new Vector2D(tx, ty);
    }
    public void draw(Graphics g) {
        g.setColor(Color.RED);
        g.fillOval((int)x - 10, (int)y - 10, 20, 20);
    }
}