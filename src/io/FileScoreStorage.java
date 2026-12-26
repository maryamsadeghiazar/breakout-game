package io;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileScoreStorage implements HighScoreStorage {

    private final Path file;

    public FileScoreStorage(String fileName) {
        this.file = Paths.get(fileName);
    }

    @Override
    public int loadHighScore() {
        try {
            return Integer.parseInt(Files.readString(file).trim());
        } catch (IOException | NumberFormatException e) {
            return 0;
        }
    }

    @Override
    public void saveHighScore(int score) {
        try {
            Files.writeString(file, String.valueOf(score));
        } catch (IOException e) {
            System.err.println("Could not save high score: " + e.getMessage());
        }
    }
}