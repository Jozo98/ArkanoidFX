package main;

import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;

import static utility.Config.*;

public class UI {

    private static final Font TITLE_FONT = Font.font("System", FontWeight.BOLD, 96);
    private static final Font MENU_FONT = Font.font("System", FontWeight.BOLD, 40);
    private static final Font HUD_FONT = Font.font("System", FontWeight.BOLD, 20);
    private final Text textHelper = new Text();

    private final Game game;
    private final GameStateManager gsm;
    private final Score score;
    private Image ball1;

    public UI(GameStateManager gsm, Game game, Score score) {
        this.gsm = gsm;
        this.game = game;
        this.score = score;
    }

    public void draw(GraphicsContext gc) {
        GameState gameState = gsm.getGameState();

        switch (gameState) {

            case TITLE:
                drawMenu(gc);
                break;

            case PLAY:
                drawHUD(gc);
                drawScore(gc);
                drawScoreText(gc);
                break;

            case GAME_OVER:
                drawGameOver(gc);
                break;
        }
    }

    private void drawMenu(GraphicsContext gc) {
        gc.setFill(Color.BLUE);
        gc.fillRect(0, 0, screenWidth, screenHeight);

        double y = tileSize * 3;

        drawTitle("Arkanoid", y, gc);
        y += tileSize * 2;
        drawOption("NEW GAME", y, gsm.getMenuNum() == 0, gc);
        y += tileSize + tileSize / 2.0;
        drawOption("LOAD GAME", y, gsm.getMenuNum() == 1, gc);
        y += tileSize + tileSize / 2.0;
        drawOption("QUIT GAME", y, gsm.getMenuNum() == 2, gc);
    }

    private void drawGameOver(GraphicsContext gc) {
        gc.setFill(Color.RED);
        gc.fillRect(0, 0, screenWidth, screenHeight);
        gc.setFill(Color.BLACK);

        double y = tileSize * 5;
        drawTitle("GAME OVER", y, gc);
        y += tileSize * 2;
        drawOption("TRY AGAIN", y, gsm.getMenuNum() == 0, gc);
        y += tileSize * 2;
        drawOption("BACK TO MENU", y, gsm.getMenuNum() == 1, gc);
    }

    private void drawHUD(GraphicsContext gc) {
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

    private void drawScore(GraphicsContext gc) {
        int x = screenWidth - tileSize / 2;
        int y = tileSize * 2;

        gc.setFill(Color.WHITE);
        gc.setFont(HUD_FONT);
        gc.setTextAlign(TextAlignment.RIGHT);

        y += tileSize / 2;
        gc.fillText(String.valueOf(score.getHighscore()), x, y);

        y += tileSize;
        gc.fillText(String.valueOf(score.getScore()), x, y);

        gc.setTextAlign(TextAlignment.LEFT);
    }

    private void drawScoreText(GraphicsContext gc) {
        int x = screenWidth - tileSize * 4 + 20;
        int y = tileSize * 2;

        gc.setFill(Color.WHITE);
        gc.setFont(HUD_FONT);

        gc.fillText("Highscore", x, y);
        y += tileSize;
        gc.fillText("Score", x, y);
    }

    //helper methods
    private void drawTitle(String text, double y, GraphicsContext gc) {
        gc.setFont(TITLE_FONT);
        double x = getCenterX(text, gc);
        gc.setFill(Color.BLACK);
        gc.fillText(text, x, y);
        gc.setFill(Color.WHITE);
        gc.fillText(text, x + 5, y + 5);
    }

    private void drawOption(String text, double y, boolean selected,GraphicsContext gc) {
        gc.setFont(MENU_FONT);
        double x = getCenterX(text, gc);
        gc.fillText(text, x, y);
        if (selected) {
            gc.fillText(">", x - tileSize, y);
        }
    }

    private double getCenterX(String text, GraphicsContext gc) {
        textHelper.setText(text);
        textHelper.setFont(gc.getFont());
        double length = textHelper.getLayoutBounds().getWidth();
        return (screenWidth - length) / 2;
    }
}