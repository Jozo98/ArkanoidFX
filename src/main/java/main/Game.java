package main;

import audio.AudioManager;
import entity.*;
import input.KeyHandler;
import utility.SaveManager;
import java.io.IOException;
import java.util.ArrayList;

import static utility.Config.screenHeight;
import static utility.Config.tileSize;

public class Game {

    private final KeyHandler keyH;
    private Spieler spieler;
    private KollisionsChecker kollisionsChecker;
    private final AudioManager audio;
    private ArrayList<Stein> steine;
    private ArrayList<Ball> balls;
    private ArrayList<Projectile> projectiles;
    private ArrayList<PowerUp> powerUps;
    private int aktuellesLevel;
    private int highscore;
    private int leben;
    private int projectileActive = 300;
    int projectileCooldown = 0;
    int PROJECTILE_COOLDOWN_MAX = 15;
    boolean projectileLeft = true;
    public int score = 0;

    public Game(KeyHandler keyH, AudioManager audio) throws IOException {
        this.keyH = keyH;
        this.audio = audio;
        spieler = new Spieler(keyH);
        steine = new ArrayList<>();
        balls = new ArrayList<>();
        powerUps = new ArrayList<>();
        projectiles = new ArrayList<>();
        aktuellesLevel = SaveManager.loadLevel();
        highscore = SaveManager.loadHighscore();
        addSteine();
        kollisionsChecker = new KollisionsChecker(keyH, spieler, steine);
        balls.add(new Ball(keyH, spieler, kollisionsChecker, audio));
        leben = 3;
    }

    public void update() throws IOException {
        spieler.update();
        updateLevels();
        updateBalls();
        updatePowerUps();
        updateProjectiles();
    }

    public void updateBalls() {
        ArrayList<Ball> toRemove = new ArrayList<>();
        int size = balls.size();
        for (int i = 0; i < size; i++) {
            Ball ball = balls.get(i);
            int steinIndex = ball.update();

            if (steinIndex != -1) {
                SteinManager.aktiviereStein(steine.get(steinIndex), ball, this);
                entferneStein(steinIndex);
                increaseScore();
            }

            if (ball.getPositionY() > screenHeight) {
                if (balls.size() == 1) {
                    leben--;
                    if (leben > 0) {
                        ball.reset();
                        audio.playLifeLost();
                    } else {
                        audio.playGameOver();
                    }
                } else {
                    toRemove.add(ball);
                }
            }
        }
        balls.removeAll(toRemove);
        keyH.spacePressed = false;
    }

    public void updatePowerUps() {
        ArrayList<PowerUp> toRemovePowerUp = new ArrayList<>();
        int size = powerUps.size();
        for (int i = 0; i < size; i++) {
            PowerUp powerUp = powerUps.get(i);
            boolean getroffen = powerUp.update();
            if (getroffen) {
                PowerUpManager.aktivierePowerUp(powerUp, this);
                toRemovePowerUp.add(powerUp);
            }
        }
        powerUps.removeAll(toRemovePowerUp);
    }

    public void updateProjectiles() {
        ArrayList<Projectile> toRemove = new ArrayList<>();
        if (keyH.qPressed && projectileActive > 0 && projectileCooldown == 0) {
            addProjectile(spieler.getPositionX(), spieler.getPositionY());
            addProjectile(spieler.getPositionX(), spieler.getPositionY());
            audio.playProjectile();
            projectileCooldown = PROJECTILE_COOLDOWN_MAX;
        }
        if (projectileCooldown > 0) {
            projectileCooldown--;
        }
        if (projectileActive > 0) {
            projectileActive--;
        }
        for (Projectile projectile : projectiles) {
            int steinIndex = projectile.update();
            if (steinIndex != -1) {
                SteinManager.aktiviereStein(steine.get(steinIndex), projectile, this);
                entferneStein(steinIndex);
                increaseScore();
                toRemove.add(projectile);
            }
            if (projectile.getPositionY() < 0) {
                toRemove.add(projectile);
            }
        }
        projectiles.removeAll(toRemove);
    }


    public void updateLevels() throws IOException {
        if (steine.isEmpty()) {
            aktuellesLevel++;
            SaveManager.saveLevel(aktuellesLevel);
            reset();
            audio.stopMusic();
            audio.playLevelClear();
        }
    }

    public void reset() {
        spieler.resetPosition();
        steine.clear();
        leben = 3;
        addSteine();
        balls.clear();
        balls.add(new Ball(keyH, spieler, kollisionsChecker, audio));
    }

    public void addSteine() {
        int y = 10;
        int abstand = 4;
        for (int i = 0; i < 16; i++) {
            int x = 4;
            y += 26;
            for (int j = 0; j < 11; j++) {
                if (Levels.levels[aktuellesLevel][j + i * 11] == 1) {
                    steine.add(new Stein(x, y, 0));
                } else if (Levels.levels[aktuellesLevel][j + i * 11] == 2) {
                    steine.add(new Stein(x, y, 1));
                } else if (Levels.levels[aktuellesLevel][j + i * 11] == 3) {
                    steine.add(new Stein(x, y, 2));
                } else if (Levels.levels[aktuellesLevel][j + i * 11] == 4) {
                    steine.add(new Stein(x, y, 3));
                } else if (Levels.levels[aktuellesLevel][j + i * 11] == 5) {
                    steine.add(new Stein(x, y, 4));
                }
                x += tileSize + abstand;
            }
        }
    }

    public void entferneStein(int steinIndex) {
        Stein stein = steine.get(steinIndex);
        steine.remove(stein);
    }

    public void addBall(int x, int y) {
        for (int i = 0; i < 2; i++) {
            Ball newBall = new Ball(keyH, spieler, kollisionsChecker, audio);
            newBall.setPositionX(x);
            newBall.setPositionY(y);
            newBall.setStartBall(true);
            double richtung = 0.8 + (balls.size() * 0.1 * i);
            newBall.resetRichtung(richtung);
            balls.add(newBall);
        }
    }

    public void addProjectile(int x, int y) {
        Projectile newProjectile = new Projectile(keyH, spieler, kollisionsChecker);
        if (projectileLeft) {
            newProjectile.setPositionX(x);
            newProjectile.setPositionY(y);
            projectileLeft = false;
        } else {
            newProjectile.setPositionX(x + tileSize * 2 - tileSize / 8);
            newProjectile.setPositionY(y);
            projectileLeft = true;
        }

        projectiles.add(newProjectile);
    }

    public void addPowerUp(Stein stein) {
        powerUps.add(new PowerUp(stein, kollisionsChecker, stein.getType(), audio));
    }

    public void startNewGame() throws IOException {
        SaveManager.resetGame();
        aktuellesLevel = SaveManager.loadLevel();
        reset();
        resetScore();
    }

    public Spieler getSpieler() {
        return spieler;
    }

    public ArrayList<Ball> getBall() {
        return balls;
    }

    public ArrayList<PowerUp> getPowerUp() {
        return powerUps;
    }

    public ArrayList<Stein> getSteine() {
        return steine;
    }

    public ArrayList<Projectile> getProjectiles() {
        return projectiles;
    }

    public boolean isGameOver() {
        return leben == 0;
    }

    public int getLeben() {
        return leben;
    }

    public int getHighscore() { return highscore;}

    public void addLeben() {
        leben++;
    }

    public void increasePlayer() {
        spieler.increasePlayer();
    }

    public void activateProjectiles() {
        projectileActive = 300;
    }

    public void increaseScore() {
        score += 40;
    }

    public void resetScore() {
        score = 0;
    }
}
