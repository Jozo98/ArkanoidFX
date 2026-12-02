package entity;

import audio.AudioManager;
import main.GamePanel;
import utility.KollisionsChecker;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import static main.Config.tileSize;

public class PowerUp extends Entitaet {

    private KollisionsChecker kollisionsChecker;
    private Stein stein;
    private int type;
    private final AudioManager audio;

    public PowerUp(GamePanel gp, Spieler spieler, Stein stein, KollisionsChecker kollisionsChecker, int type,
                   AudioManager audio) {

        this.gp = gp;
        this.kollisionsChecker = kollisionsChecker;
        this.stein = stein;
        this.type = type;
        this.audio = audio;

        setDefaultValues();

    }
    @Override
    public void setDefaultValues() {
        x = stein.getPositionX() + (double) tileSize / 4;
        y= stein.getPositionY();
        geschwindigkeit = 6;
    }


    public boolean update() {
        y += geschwindigkeit;
        boolean getroffen = kollisionsChecker.powerUpKollidiertMitSpieler(this);
        if(getroffen) {
            audio.playPowerUpCollected();
            return true;
        }
        return false;
    }

    @Override
    public void draw(GraphicsContext gc) {
        if (this.type == 4) {
            gc.setFill(Color.GREY);
        }else {
            gc.setFill(Color.WHITE);
        }
        gc.fillRect(x, y, tileSize / 2.0, tileSize / 2.0);
    }

    public int getPositionX() {
        return  (int) x;
    }

    public int getPositionY() {
        return  (int) y;
    }

    public int getType() {
        return type;
    }
}