package main;

import audio.AudioManager;
import input.KeyHandler;

import java.io.IOException;

public class GameStateManager {

    private KeyHandler keyH;
    private final AudioManager audio;
    private GameState gameState;
    private Game game;
    private int menuNum = 0;

    public GameStateManager(KeyHandler keyH, AudioManager audio, Game game) {
        this.keyH = keyH;
        this.audio = audio;
        this.gameState = GameState.TITLE;
        this.game = game;
        audio.playMenuMusic();
    }

    public void updateGameState() throws IOException {

        switch (gameState) {
            case TITLE:
                if (!keyH.enterPressed) {
                    return;
                }
                if (menuNum == 0) {
                    game.startNewGame();
                    gameState = GameState.PLAY;
                    audio.stopMusic();
                } else if (menuNum == 1) {
                    gameState = GameState.PLAY;
                    game.reset();
                    audio.stopMusic();
                } else if (menuNum == 2) {
                    gameState = GameState.EXIT;
                }
                break;
            case PLAY:
                if (game.isGameOver()) {
                    gameState = GameState.GAME_OVER;
                } else if (keyH.escapePressed) {
                    gameState = GameState.TITLE;
                    audio.playMenuMusic();
                }
                break;
            case GAME_OVER:
                if (!keyH.enterPressed) {
                    return;
                }
                if (menuNum == 0) {
                    game.reset();
                    gameState = GameState.PLAY;
                } else if (menuNum == 1) {
                    gameState = GameState.TITLE;
                    audio.playMenuMusic();
                }
                break;
//            case LOAD:
//                if (keyH.escapePressed) {
//                    gameState = GameState.TITLE;
//                }
//                break;
        }
    }

    public GameState getGameState() {
        return gameState;
    }

    public int getMenuNum() {
        return menuNum;
    }

    public int setMenuNum(int menuNum) {
        this.menuNum = menuNum;
        return menuNum;
    }
}
