package Main;

import Main.Level.Level;

import java.util.ArrayList;
import java.util.List;

public class Campaign {
    private final List<Level> levels;
    private final int numberOfLevels;
    private int currentLevel = 1;
    private int lives = 3;

    public Campaign(List<Level> levels) {
        this.levels = levels;
        this.numberOfLevels = levels.size();
    }

    public Level getLevel (int level) {
        return levels.get(level-1);
    }
    public int getNumberOfLevels() {
        return numberOfLevels;
    }
    public Level nextLevel() {
        this.currentLevel ++;
        return levels.get(currentLevel-1);
    }
    public void setLives(int lives) {
        this.lives = lives;
    }
    public int getLives() {
        return this.lives;
    }
    public void decreaseLives(int lives) {
        System.out.println(levels.get(0));
        System.out.println(levels.get(1));
        System.out.println(levels.get(2));
        this.lives -= lives;
    }
    public int getCurrentLevel() {
        return this.currentLevel;
    }
    public void setCurrentLevel(int level) {
        this.currentLevel = level;
    }
}
