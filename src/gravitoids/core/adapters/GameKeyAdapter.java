package gravitoids.core.adapters;

import gravitoids.core.Game;

import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;

public class GameKeyAdapter extends KeyAdapter {
    private Game game;

    public GameKeyAdapter(Game game) {
        this.game = game;
    }

    @Override
    public void keyReleased(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_BACK_SPACE: {
                this.game.initToDefaultState();
            }
        }
    }
}
