import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

class GamePanel extends JPanel implements ActionListener, KeyListener {
    Timer timer;
    Player player;
    ArrayList<Enemy> enemies;
    ArrayList<Projectile> projectiles;

    public GamePanel() {
        this.setFocusable(true);
        this.addKeyListener(this);
        this.setBackground(Color.BLACK);
        player = new Player(400, 500);
        enemies = new ArrayList<>();
        projectiles = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            Enemy e = new Enemy(100 + i * 100, 0);
            e.setFormationTarget(100 + i * 100, 100);
            enemies.add(e);
        }
        timer = new Timer(16, this);
    }

    public void startGameLoop() {
        timer.start();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        player.update();
        for (Projectile p : projectiles) p.update();
        for (Enemy enemy : enemies) {
            enemy.update(player);
        }
        repaint();
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        player.draw(g);
        for (Enemy enemy : enemies) enemy.draw(g);
        for (Projectile p : projectiles) p.draw(g);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        player.keyPressed(e);
        if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            projectiles.add(new Projectile(player.x, player.y));
        }
    }

    @Override public void keyReleased(KeyEvent e) { player.keyReleased(e); }
    @Override public void keyTyped(KeyEvent e) {}
}
