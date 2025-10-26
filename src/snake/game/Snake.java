package snake.game;

import java.util.LinkedList;
import java.util.List;

/**
 *
 * @author muhab
 */
public class Snake {

    private final LinkedList<Point> body;
    private Direction currentDirection, nextDirection;
    private boolean growing;

    public Snake(int startX, int startY) {
        this.body = new LinkedList<>();
        this.body.add(new Point(startX, startY));
        this.body.add(new Point(startX - 13, startY));
        this.currentDirection = Direction.RIGHT;
        this.nextDirection = Direction.RIGHT;
        this.growing = false;
    }

    public void setDirection(Direction direction) {
        if (!direction.isOpposite(this.currentDirection)) {
            this.nextDirection = direction;
        }
    }

    public void move() {
        this.currentDirection = this.nextDirection;
        Point head = this.body.getFirst();
        Point newHead = new Point(
                head.getX() + this.currentDirection.getDx(),
                head.getY() + this.currentDirection.getDy()
        );
        this.body.addFirst(newHead);
        if (!this.growing) {
            this.body.removeLast();
        } else {
            this.growing = false;
        }
    }

    public void grow() {
        this.growing = true;
    }

    public Point getHead() {
        return this.body.getFirst();
    }

    public List<Point> getBody() {
        return this.body;
    }

    public Direction getCurrentDirection() {
        return this.currentDirection;
    }

    public boolean checkSelfCollision() {
        Point head = this.getHead();
        for (int i = 4; i < this.body.size(); i++) {
            Point segment = this.body.get(i);
            if (head.distanceTo(segment) < 10) {
                return true;
            }
        }
        return false;
    }

    public int getLength() {
        return this.body.size();
    }
}
