package gravitoids;

import gravitoids.core.Game;
import gravitoids.math.Vec2;

import javax.swing.JFrame;

public final class Gravitoids {
    private Gravitoids() {}

    public static void main(String[] args) {
        JFrame frame = new JFrame("Gravitoids 2.0");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        Vec2 screenSize = new Vec2(800, 800);
        Game game = new Game(screenSize);

        frame.add(game);
        frame.pack();

        frame.setSize((int) screenSize.getX(), (int) screenSize.getY());

        frame.setVisible(true);

        game.startGameLoop();
    }
}
