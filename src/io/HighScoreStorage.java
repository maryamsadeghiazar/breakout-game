package io;

public interface HighScoreStorage {
    int loadHighScore();
    void saveHighScore(int score);
}