package Main.Campaign;

import Main.Level.Level;

import java.util.List;

public class Campaign {
    private final List<Level> levels;
    private final int numberOfLevels;
    private int currentLevel = 1;
    private int lives = 5;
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
    private String getCampaignName() {
        return this.campaignName;
    }
    private List<Level> getLevels() {
        return this.levels;
    }

    @Override
    public String toString() {
        return campaignName;
    }
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Campaign other = (Campaign) obj;
        return (this.lives == other.getLives()) && (this.campaignName.equals(other.getCampaignName())) && (this.currentLevel == other.getCurrentLevel()) && (this.numberOfLevels == other.getNumberOfLevels()) && (this.levels == other.getLevels());
    }




}
