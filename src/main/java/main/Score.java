package main;

import utility.SaveManager;

import java.io.IOException;

public class Score {
    private int score = 0;
    private int highscore;

    public Score() throws IOException {
        highscore = SaveManager.loadHighscore();
    }

    public void increaseScore() {
        score += 40;
        if (score > highscore)
            highscore = score;
    }

    public void resetScore() throws IOException {
        score = 0;
        SaveManager.saveHighscore(highscore);
    }

    public int getHighscore() {
        return highscore;
    }

    public int getScore() {
        return score;
    }
}
