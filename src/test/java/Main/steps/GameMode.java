package Main.steps;

import Main.GameEngine;
import Main.Level.PredefinedLevels;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class GameMode {
    GameEngine g1;
    @Given("that a game mode has not been chosen")
    public void thatAGameModeHasNotBeenChosen() {
        g1 = new GameEngine();
    }

    @When("{string} is selected")
    public void isSelected(String mode) {
        g1.selectGameMode(mode);
    }

    @Then("the first level has been loaded into the game engine")
    public void theFirstLevelHasBeenLoadedIntoTheGameEngine() {
        Assert.assertEquals(g1.getLevel(),PredefinedLevels.level1);
    }

    @When("{string} is selected with {string} difficulty")
    public void isSelectedWithDifficulty(String mode, String difficulty) {

    }
    @Then("a random level of {string} difficulty has been loaded")
    public void aRandomLevelOfDifficultyHasBeenLoaded(String difficulty) {
        g1.setLevel(g1.chooseRandomLevel(difficulty));
        Assert.assertEquals(g1.getLevel().getDifficulty(),difficulty);
    }



}
