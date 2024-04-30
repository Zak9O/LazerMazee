package View.Controllers;

import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;
import java.nio.file.Paths;

public class GameSounds {

    private static MediaPlayer mediaPlayer;
    private static MediaPlayer mediaPlayer1;
    public static void playBackgroundMusic() {
        String musicPath = Paths.get("src/main/Resources/Sounds/background-music.mp3").toUri().toString();
        Media media = new Media(musicPath);
        mediaPlayer = new MediaPlayer(media);
        mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE);
        mediaPlayer.setVolume(0.4);
        mediaPlayer.play();
    }

    public void stop() {
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }

    public static void playSummoningSound() {
        String musicFile = "src/main/Resources/Sounds/introSound.mp3";

        Media sound = new Media(new File(musicFile).toURI().toString());
        mediaPlayer1 = new MediaPlayer(sound);
        mediaPlayer1.play();
    }

    public static void playLaserSound() {
        AudioClip audio = new AudioClip(new File("src/main/Resources/Sounds/laser-sound.mp3").toURI().toString());
        audio.setVolume(1);
        audio.play();
    }



}
