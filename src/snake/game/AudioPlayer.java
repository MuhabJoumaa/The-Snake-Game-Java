package snake.game;

import java.io.File;
import java.io.IOException;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

/**
 *
 * @author muhab
 */
public class AudioPlayer {

    private final File eatSoundFile, backgroundMusicFile;
    private Clip backgroundMusicClip;

    public AudioPlayer() {
        this.eatSoundFile = new File("sounds/eat.wav");
        this.backgroundMusicFile = new File("sounds/music.wav");
        this.startBackgroundMusic();
    }
    
    private void startBackgroundMusic() {
        try {
            this.backgroundMusicClip = AudioSystem.getClip();
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(this.backgroundMusicFile);
            this.backgroundMusicClip.open(audioStream);
            this.backgroundMusicClip.loop(Clip.LOOP_CONTINUOUSLY);
            this.backgroundMusicClip.start();
        } catch (IOException | LineUnavailableException | UnsupportedAudioFileException e) {
            System.err.println("Error playing background music: " + e.getMessage());
        }
    }

    public void playEatSound() {
        this.playSound(this.eatSoundFile);
    }

    private void playSound(File soundFile) {
        try {
            Clip clip = AudioSystem.getClip();
            AudioInputStream audioStream = AudioSystem.getAudioInputStream(soundFile);
            clip.open(audioStream);
            clip.start();
        } catch (IOException | LineUnavailableException | UnsupportedAudioFileException e) {
            System.err.println("Error playing sound: " + e.getMessage());
        }
    }
}
