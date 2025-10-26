package snake.game;

import javax.swing.JFrame;
import javax.swing.ImageIcon;
import java.io.File;
import javax.swing.SwingUtilities;

public class SnakeGame {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Snake Game");
            File iconFile = new File("pics/icon.png");
            if (iconFile.exists()) {
                frame.setIconImage(new ImageIcon(iconFile.getAbsolutePath()).getImage());
            }
            GameBoard gameBoard = new GameBoard();
            frame.add(gameBoard);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setResizable(false);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}
