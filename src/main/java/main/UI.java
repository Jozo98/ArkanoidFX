package main;

import input.KeyHandler;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

import static utility.Config.*;

public class UI {

    private final KeyHandler keyH;
    private final Game game;
    private GameStateManager gsm;
    private GraphicsContext gc;
    private Image ball1;

    public UI(GameStateManager gsm, KeyHandler keyH, Game game) {
        this.gsm = gsm;
        this.keyH = keyH;
        this.game = game;
    }

    public void draw(GraphicsContext gc) {

        this.gc = gc;
        GameState gameState = gsm.getGameState();

        switch (gameState) {

            case TITLE:
                drawMenu();
                if (keyH.upPressed && gsm.getMenuNum() > 0) {
                    gsm.setMenuNum(gsm.getMenuNum() - 1);
                } else if (keyH.downPressed && gsm.getMenuNum() < 2) {
                    gsm.setMenuNum(gsm.getMenuNum() + 1);
                }
                if (keyH.escapePressed || keyH.enterPressed) {
                    gsm.setMenuNum(0);
                    keyH.escapePressed = false;
                    keyH.enterPressed = false;
                }
                if (keyH.downPressed || keyH.upPressed) {
                    keyH.downPressed = false;
                    keyH.upPressed = false;
                }
                break;

            case PLAY:
                drawHUD();
                drawScore();
                break;

            case GAME_OVER:
                drawGameOver();
                if (keyH.upPressed && gsm.getMenuNum() > 0) {
                    gsm.setMenuNum(gsm.getMenuNum() - 1);
                } else if (keyH.downPressed && gsm.getMenuNum() < 1) {
                    gsm.setMenuNum(gsm.getMenuNum() + 1);
                }
                break;
        }
    }

    public void drawMenu() {
        gc.setFill(Color.BLUE);
        gc.fillRect(0, 0, screenWidth, screenHeight);

        gc.setFont(Font.font("System", FontWeight.BOLD, 96));
        String text = "Arkanoid";

        double x = getCenterX(text);
        double y = tileSize * 3;

        gc.setFill(Color.BLACK);
        gc.fillText(text, x, y);

        gc.setFill(Color.WHITE);
        gc.fillText(text, x + 5, y + 5);

        gc.setFont(Font.font("System", FontWeight.BOLD, 40));
        text = "NEW GAME";
        x = getCenterX(text);
        y += tileSize * 2;
        gc.fillText(text, x, y);
        if (gsm.getMenuNum() == 0) {
            gc.fillText(">", x - tileSize, y);
        }

        text = "LOAD GAME";
        x = getCenterX(text);
        y += tileSize + tileSize / 2.0;
        gc.fillText(text, x, y);
        if (gsm.getMenuNum() == 1) {
            gc.fillText(">", x - tileSize, y);

        }

        text = "QUIT GAME";
        x = getCenterX(text);
        y += tileSize + tileSize / 2.0;
        gc.fillText(text, x, y);
        if (gsm.getMenuNum() == 2) {
            gc.fillText(">", x - tileSize, y);
        }
    }

    public double getCenterX(String text) {
        Text helper = new Text(text);
        helper.setFont(gc.getFont());
        double length = helper.getLayoutBounds().getWidth();
        return (screenWidth - length) / 2;
    }

    public void drawHUD() {
        if (ball1 == null) {
            ball1 = new Image(getClass().getResourceAsStream("/Ball.png"));
        }

        int ballSize = tileSize / 2;
        int startX = 0;
        int y = tileSize * 15 + tileSize / 2;

        for (int i = 0; i < game.getLeben(); i++) {
            gc.drawImage(ball1, startX + i * ballSize, y, ballSize, ballSize);
        }
        gc.setFill(Color.SILVER);
        gc.fillRect(screenWidth - tileSize * 4, 0, 5, screenHeight);
    }

    public void drawScore() {
        String text = "Highscore";
        int x = screenWidth - tileSize / 2 * 7;
        int y = tileSize * 2;
        gc.setFill(Color.WHITE);
        gc.setFont(Font.font("System", FontWeight.BOLD, 20));
        gc.fillText(text, x, y);

        x += tileSize / 2;
        y += tileSize / 2;
        text = String.valueOf(game.getHighscore());
        gc.fillText(text, x, y);

        text = "Score";
        x = screenWidth - tileSize / 2 * 7;
        y += tileSize * 2;
        gc.fillText(text, x, y);

        text = String.valueOf(game.score);
        x += tileSize / 2;
        y += tileSize / 2;
        gc.fillText(text, x, y);
    }

    public void drawGameOver() {
        gc.setFill(Color.RED);
        gc.fillRect(0, 0, screenWidth, screenHeight);
        gc.setFill(Color.BLACK);
        gc.setFont(Font.font("System", FontWeight.BOLD, 96));
        String text = "Game Over";
        double x = getCenterX(text);
        double y = tileSize * 5;
        gc.fillText(text, x, y);
        gc.setFill(Color.WHITE);
        gc.fillText(text, x + 5, y + 5);

        gc.setFont(Font.font("System", FontWeight.BOLD, 40));
        text = "TRY AGAIN";
        x = getCenterX(text);
        y += tileSize * 2;
        gc.fillText(text, x, y);
        if (gsm.getMenuNum() == 0) {
            gc.fillText(">", x - tileSize, y);
        }

        gc.setFont(Font.font("System", FontWeight.BOLD, 40));
        text = "BACK TO MENU";
        x = getCenterX(text);
        y += tileSize * 2;
        gc.fillText(text, x, y);
        if (gsm.getMenuNum() == 1) {
            gc.fillText(">", x - tileSize, y);
        }
    }
}