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

    public void updateMenuNum() {

        switch (gameState) {

            case TITLE:
                if (keyH.upPressed && menuNum > 0) {
                    menuNum--;
                } else if (keyH.downPressed && menuNum < 2) {
                    menuNum++;
                }
                if (keyH.escapePressed || keyH.enterPressed) {
                    menuNum = 0;
                    keyH.escapePressed = false;
                    keyH.enterPressed = false;
                }
                if (keyH.downPressed || keyH.upPressed) {
                    keyH.downPressed = false;
                    keyH.upPressed = false;
                }
                break;

            case PLAY:
                break;

            case GAME_OVER:
                if (keyH.upPressed && menuNum > 0) {
                    menuNum--;
                } else if (keyH.downPressed && menuNum < 1) {
                    menuNum++;
                }
                break;
        }
    }


        public GameState getGameState () {
            return gameState;
        }

        public int getMenuNum () {
            return menuNum;
        }
    }
