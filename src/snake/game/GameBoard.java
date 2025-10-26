package snake.game;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.List;
import javax.imageio.ImageIO;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.Timer;

/**
 *
 * @author muhab
 */
public class GameBoard extends JPanel implements ActionListener, KeyListener {

    private static final int BOARD_WIDTH = 400, BOARD_HEIGHT = 400, GAME_SPEED = 100;
    private final Snake snake;
    private final Food food;
    private final Timer gameTimer;
    private int score;
    private boolean gameOver;
    private BufferedImage background;
    private ImageIcon bodyIcon, appleIcon, headRightIcon, headLeftIcon,
            headUpIcon, headDownIcon;
    private AudioPlayer audioPlayer;

    public GameBoard() {
        this.snake = new Snake(20, 20);
        this.food = new Food();
        this.score = 0;
        this.gameOver = false;
        this.audioPlayer = new AudioPlayer();
        this.loadResources();
        this.setPreferredSize(new Dimension(BOARD_WIDTH, BOARD_HEIGHT));
        this.setBackground(Color.PINK);
        this.setFocusable(true);
        this.addKeyListener(this);
        this.gameTimer = new Timer(GAME_SPEED, this);
        this.gameTimer.start();
    }

    private void loadResources() {
        try {
            this.background = ImageIO.read(new File("pics/bg.jpg"));
            this.bodyIcon = new ImageIcon("pics/body.png");
            this.appleIcon = new ImageIcon("pics/apl.png");
            this.headRightIcon = new ImageIcon("pics/right.png");
            this.headLeftIcon = new ImageIcon("pics/left.png");
            this.headUpIcon = new ImageIcon("pics/up.png");
            this.headDownIcon = new ImageIcon("pics/down.png");
        } catch (IOException e) {
            System.err.println("Error loading resources: " + e.getMessage());
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (this.background != null) {
            g.drawImage(this.background, 0, 0, this);
        }
        g.setFont(new Font("Arial", Font.BOLD, 20));
        g.setColor(Color.WHITE);
        g.drawString("Score: " + this.score, 300, 20);
        if (this.appleIcon != null) {
            Point foodPos = this.food.getPosition();
            this.appleIcon.paintIcon(this, g, foodPos.getX(), foodPos.getY());
        }
        this.drawSnake(g);
    }

    private void drawSnake(Graphics g) {
        Point head = this.snake.getHead();
        ImageIcon headIcon = this.getHeadIcon();
        if (headIcon != null) {
            headIcon.paintIcon(this, g, head.getX(), head.getY());
        }
        List<Point> body = this.snake.getBody();
        for (int i = 1; i < body.size(); i++) {
            Point segment = body.get(i);
            if (this.bodyIcon != null) {
                this.bodyIcon.paintIcon(this, g, segment.getX(), segment.getY());
            }
        }
    }

    private ImageIcon getHeadIcon() {
        switch (this.snake.getCurrentDirection()) {
            case RIGHT:
                return this.headRightIcon;
            case LEFT:
                return this.headLeftIcon;
            case UP:
                return this.headUpIcon;
            case DOWN:
                return this.headDownIcon;
            default:
                return this.headRightIcon;
        }
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (!this.gameOver) {
            this.snake.move();
            this.checkCollisions();
            this.repaint();
        }
    }

    private void checkCollisions() {
        Point head = this.snake.getHead();
        if (head.getX() < 0 || head.getX() >= BOARD_WIDTH
                || head.getY() < 0 || head.getY() >= BOARD_HEIGHT) {
            this.endGame();
            return;
        }
        if (this.snake.checkSelfCollision()) {
            this.endGame();
            return;
        }
        Rectangle headBounds = new Rectangle(head.getX() + 1, head.getY() + 1, 11, 11);
        if (headBounds.intersects(this.food.getBounds())) {
            this.snake.grow();
            this.food.respawn();
            this.score++;
            this.audioPlayer.playEatSound();
        }
    }

    private void endGame() {
        this.gameOver = true;
        this.gameTimer.stop();
        String message = "Game Over!\n"
                + "Your Score: " + this.score + "\n"
                + "Developed By Muhab Joumaa";
        JOptionPane.showMessageDialog(
                this,
                message,
                "Game Over",
                javax.swing.JOptionPane.INFORMATION_MESSAGE
        );
        System.exit(0);
    }

    @Override
    public void keyPressed(KeyEvent e) {
        switch (e.getKeyCode()) {
            case KeyEvent.VK_UP:
                this.snake.setDirection(Direction.UP);
                break;
            case KeyEvent.VK_DOWN:
                this.snake.setDirection(Direction.DOWN);
                break;
            case KeyEvent.VK_LEFT:
                this.snake.setDirection(Direction.LEFT);
                break;
            case KeyEvent.VK_RIGHT:
                this.snake.setDirection(Direction.RIGHT);
                break;
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyReleased(KeyEvent e) {
    }
}
