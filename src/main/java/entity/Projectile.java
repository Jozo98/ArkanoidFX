package entity;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import main.KeyHandler;
import main.KollisionsChecker;

import static utility.Config.tileSize;

public class Projectile extends Entitaet {

    private Spieler spieler;
    private KollisionsChecker kollisionsChecker;
    int projectileWidth = tileSize / 8;
    int projectileHeight = tileSize /4;

    public Projectile (KeyHandler keyH, Spieler spieler , KollisionsChecker kollisionsChecker) {
        this.keyH = keyH;
        this.spieler = spieler;
        this.kollisionsChecker = kollisionsChecker;

        setDefaultValues();
    }

    @Override
    public void setDefaultValues() {
        x = spieler.getPositionX();
        y= spieler.getPositionY();
        geschwindigkeit = 20;
    }

    public int update() {
        y -= geschwindigkeit;
        return kollisionsChecker.pruefeKollisionProjectileSteine(this);
}

    public void draw(GraphicsContext gc) {
        gc.setFill(Color.GOLD);
        gc.fillRect(x, y, projectileWidth, projectileHeight);
    }

    public int getPositionX() {
        return (int) this.x;
    }

    public int getPositionY() {
        return (int) this.y;
    }

    public void setPositionX(int x) {
        this.x = x;
    }

    public void setPositionY(int y) {
        this.y = y;
    }
}
