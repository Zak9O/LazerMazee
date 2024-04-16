package Main.steps;

import Main.Board;
import Main.Difficulty;
import Main.GameEngine;
import Main.GameModeStatusCode;
import Main.Level.PredefinedLevels;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class GameMode {
    GameEngine g1;
    @Given("a game where a game mode has not been chosen")
    public void aGameWhereAGameModeHasNotBeenChosen() {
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
        g1.selectGameMode(mode,Difficulty.valueOf(difficulty));
    }
    @Then("a random level of {string} difficulty has been loaded")
    public void aRandomLevelOfDifficultyHasBeenLoaded(String difficulty) {
        Assert.assertEquals(g1.getLevel().getDifficulty(),Difficulty.valueOf(difficulty));
    }

    @Given("a game in {string} on level {int}")
    public void aGameInOnLevel(String mode, int level) {
        g1 = new GameEngine();
        g1.setGameMode(mode);
        g1.setLevel(PredefinedLevels.values()[level-1]);
    }

    @And("the game engines board is equal to the solution board of level {int}")
    public void theGameEnginesBoardIsEqualToTheSolutionBoardOfLevel(int level) {
        g1.setBoard(PredefinedLevels.values()[level-1].getSolutionBoard());
    }

    @When("the solution is checked")
    public void theSolutionIsChecked() {
        //response = g1.checkSolution();
    }

    @Then("the level after level {int} has been loaded")
    public void theLevelAfterLevelHasBeenLoaded(int level) {
        Assert.assertEquals(g1.getLevel(),PredefinedLevels.values()[level]);
    }

    @Then("a state of {string} has been raised")
    public void aStateOfHasBeenRaised(String state) {
        GameModeStatusCode expected = GameModeStatusCode.valueOf(state);
        //Assert.assertEquals(expected,response);
    }

    @Given("a game in {string} on the final level")
    public void aGameInOnTheFinalLevel(String mode) {
        g1 = new GameEngine();
        g1.setGameMode(mode);
        g1.setLevel(PredefinedLevels.values()[PredefinedLevels.values().length-1]);
    }

    @And("the game engines board is equal to the solution board of the final level")
    public void theGameEnginesBoardIsEqualToTheSolutionBoardOfTheFinalLevel() {
        g1.setBoard(PredefinedLevels.values()[PredefinedLevels.values().length-1].getSolutionBoard());
    }


    @And("the game engines board is not equal to the solution board of level {int}")
    public void theGameEnginesBoardIsNotEqualToTheSolutionBoardOfLevel(int level) {
        g1.setBoard(new Board());
    }

    @And("the game engines number of lives is {int}")
    public void theGameEnginesNumberOfLivesIs(int lives) {
        g1.setLives(lives);
    }

    @And("the game engine has {int} lives")
    public void theGameEngineHasLives(int lives) {
        Assert.assertEquals(g1.getLives(),lives);
    }

    @Then("the level {int} has been reloaded into the game engine")
    public void theLevelHasBeenReloadedIntoTheGameEngine(int level) {
        Assert.assertEquals(g1.getLevel(),PredefinedLevels.values()[level-1]);
    }

    @And("the game engines number of lives is decreased by {int}")
    public void theGameEnginesNumberOfLivesIsDecreasedBy(int lives) {
        int prevLives = g1.getLives();
        g1.decreaseLives(lives);
        Assert.assertEquals(g1.getLives(),prevLives-lives);
    }
}
