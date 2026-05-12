package gravitoids.entity;

import java.awt.Graphics2D;

/**
 * Provides draw mainly to objects that extend Entity and some other
 */
public interface Renderable {
    void draw(Graphics2D g2d);
}
