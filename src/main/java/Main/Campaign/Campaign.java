package Main.Campaign;

import Main.Level.Level;

import java.util.List;

public class Campaign {
    private final List<Level> levels;
    private final int numberOfLevels;
    private int currentLevel = 1;
    private int lives = 3;
    private final String campaignName;

    public Campaign(List<Level> levels, String campaignName) {
        this.levels = levels;
        this.numberOfLevels = levels.size();
        this.campaignName = campaignName;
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
        this.lives -= lives;
    }
    public int getCurrentLevel() {
        return this.currentLevel;
    }
    public void setCurrentLevel(int level) {
        this.currentLevel = level;
    }
    public String getName() {
        return campaignName;
    }
    @Override
    public String toString() {
        return campaignName;
    }
}
