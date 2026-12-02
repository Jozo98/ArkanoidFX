package audio;

public class AudioManager {
    private final Sound sound = new Sound();

    public void playMenuMusic() {
        sound.setFile(2);
        sound.play();
        sound.loop();
    }

    public void stopMusic() {
        sound.stop();
    }

    public void playPowerUpCollected() {
        playSoundEffect(1);
    }

    public void playProjectile() {
        playSoundEffect(3);
    }

    public void playBallBounce() {
        playSoundEffect(6);
    }

    public void playBrickHit() {
        playSoundEffect(7);
    }

    public void playLevelClear() {
        playSoundEffect(9);
    }

    public void playLifeLost() {
        playSoundEffect(10);
    }

    public void playGameOver() {
        playSoundEffect(11);
    }

    private void playSoundEffect(int id) {
        sound.setFile(id);
        sound.play();
    }
}