package entity;

import input.KeyHandler;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;

import static utility.Config.screenWidth;
import static utility.Config.tileSize;

public class Spieler extends Entitaet {

    int startPosX = 240;
    int startPosY = 720;
    int playerWidth = tileSize * 2;
    int playerHeight = tileSize / 2;
    int startGeschwindigkeit = 10;
    private long increaseEndTime = 0;

    public Spieler(KeyHandler keyH) {
        this.keyH = keyH;

        setDefaultValues();
    }

    @Override
    public void setDefaultValues() {
        x = startPosX;
        y = startPosY;
        geschwindigkeit = startGeschwindigkeit;
    }

    public void update() {
        if (keyH.leftPressed && getPositionX() > 0) {
            x -= geschwindigkeit;
        } else if (keyH.rightPressed && getPositionX() + playerWidth < screenWidth - 4 * tileSize) {
            x += geschwindigkeit;
        }
        if (increaseEndTime > 0 && System.currentTimeMillis() > increaseEndTime) {
            playerWidth = tileSize * 2;
            x += tileSize / 2;
            increaseEndTime = 0;
        }
    }

    @Override
    public void draw(GraphicsContext gc) {
        gc.setFill(Color.WHITE);
        gc.fillRect(x, y, playerWidth, playerHeight);
    }

    public int getPositionX() {
        return (int) x;
    }

    public int getPositionY() {
        return (int) y;
    }

    public void resetPosition() {
        x = startPosX;
        y = startPosY;
    }

    public void setSize(int playerWidth) {
        this.playerWidth = playerWidth;

    }

    public void increasePlayer() {
        setSize(tileSize * 3);
        x -= tileSize / 2;
        increaseEndTime = System.currentTimeMillis() + 8000;
    }

    public int getWidth() {
        return this.playerWidth;
    }
}