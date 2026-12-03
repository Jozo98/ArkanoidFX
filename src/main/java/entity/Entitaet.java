package entity;

import input.KeyHandler;
import javafx.scene.canvas.GraphicsContext;

abstract class Entitaet {

    public double x, y;
    public int geschwindigkeit;
    KeyHandler keyH;

    public void setDefaultValues() {

    }

    public void draw(GraphicsContext gc) {
    }
}