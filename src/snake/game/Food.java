package snake.game;

import java.awt.Rectangle;
import java.util.Random;

/**
 *
 * @author muhab
 */
public class Food {

    private Point position;
    private final Random random;
    private static final int MIN_POS = 50, MAX_POS = 340, SIZE = 25;

    public Food() {
        this.random = new Random();
        this.respawn();
    }

    public final void respawn() {
        int x = this.random.nextInt(MAX_POS - MIN_POS) + MIN_POS;
        int y = this.random.nextInt(MAX_POS - MIN_POS) + MIN_POS;
        this.position = new Point(x, y);
    }

    public Point getPosition() {
        return this.position;
    }

    public Rectangle getBounds() {
        return new Rectangle(this.position.getX(), this.position.getY(), SIZE, SIZE);
    }
}
