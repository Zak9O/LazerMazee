package Main.Campaign;

import Main.Level.Level;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;

public class Campaign {
    @JsonProperty("levels")
    private final List<Level> levels;
    @JsonProperty("numberOfLevels")
    private final int numberOfLevels;
    @JsonProperty("currentLevel")
    private int currentLevel = 1;
    @JsonProperty("lives")
    private int lives = 5;
    @JsonProperty("campaignName")
    private final String campaignName;


    public Campaign(List<Level> levels, String campaignName) {
        this.levels = levels;
        this.numberOfLevels = levels.size();
        this.campaignName = campaignName;
    }

    @JsonCreator
    public Campaign(@JsonProperty("levels") List<Level> levels, @JsonProperty("campaignName") String campaignName, @JsonProperty("lives") int lives, @JsonProperty("currentLevel") int currentLevel) {
        this.levels = levels;
        this.numberOfLevels = levels.size();
        this.campaignName = campaignName;
        this.lives = lives;
        this.currentLevel = currentLevel;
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
        System.out.println("I AM DECREASING YOUR LIVES");
        this.lives -= lives;
    }
    public int getCurrentLevel() {
        return this.currentLevel;
    }
    public void setCurrentLevel(int level) {
        this.currentLevel = level;
    }
    public String getCampaignName() {
        return this.campaignName;
    }
    public List<Level> getLevels() {
        return this.levels;
    }

    public boolean checkIfLevelIsLastInCampaign(Level level) {
        int lastIndex = levels.size() -1;
        return level.getId() == levels.get(lastIndex).getId();
    }
    
    public boolean isLivesPositive() {
        return this.lives != 0;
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
        return (this.lives == other.getLives()) && (this.campaignName.equals(other.getCampaignName())) && (this.currentLevel == other.getCurrentLevel()) && (this.numberOfLevels == other.getNumberOfLevels()) && (this.levels.equals(other.getLevels()));
    }

}
