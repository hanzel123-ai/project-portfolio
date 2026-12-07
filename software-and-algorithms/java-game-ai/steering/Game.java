// Game.java
import javax.swing.*;

public class Game {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Steering Behaviours Game");
        GamePanel panel = new GamePanel();

        frame.add(panel);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(800, 600);
        frame.setResizable(false);
        frame.setVisible(true);

        panel.startGameLoop();
    }
}