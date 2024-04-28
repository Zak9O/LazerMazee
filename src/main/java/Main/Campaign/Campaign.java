package Main.Campaign;

import Main.Level.Level;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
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

    public Level getLevel(int level) {
        return levels.get(level - 1);
    }

    public int getNumberOfLevels() {
        return numberOfLevels;
    }

    public Level nextLevel() {
        currentLevel++;
        return levels.get(currentLevel - 1);
    }

    public void setLives(int lives) {
        this.lives = lives;
    }

    public int getLives() {
        return lives;
    }

    public void decreaseLives(int lives) {
        System.out.println("I AM DECREASING YOUR LIVES");
        this.lives -= lives;
    }

    public int getCurrentLevel() {
        return currentLevel;
    }

    public void setCurrentLevel(int level) {
        this.currentLevel = level;
    }

    public String getCampaignName() {
        return campaignName;
    }

    public List<Level> getLevels() {
        return levels;
    }

    public boolean checkIfLevelIsLastInCampaign(Level level) {
        int lastIndex = levels.size() - 1;
        return level.getId() == levels.get(lastIndex).getId();
    }
    @JsonIgnore
    public boolean isLivesPositive() {
        return lives != 1;
    }


    @Override
    public String toString() {
        return campaignName;
    }

    @Override
    public int hashCode() {
        int result = 7;
        int c1,c2,c3,c4,c5;
        c1 = this.lives;
        c2 = this.currentLevel;
        c3 = this.numberOfLevels;
        c4 = this.levels.hashCode();
        c5 = this.campaignName.hashCode();
        result = 37*result* (c1+c2+c3+c4+c5);
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Campaign other = (Campaign) obj;
        return (lives == other.getLives()) && (campaignName.equals(other.getCampaignName())) && (currentLevel == other.getCurrentLevel()) && (numberOfLevels == other.getNumberOfLevels()) && (levels.equals(other.getLevels()));
    }

}
