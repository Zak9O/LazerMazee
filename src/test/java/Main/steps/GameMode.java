package Main.steps;

import Main.*;
import Main.Level.PredefinedLevels;
import Main.Pieces.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

public class GameMode {
    GameEngine gameEngine;
    @Given("a game where a game mode has not been chosen")
    public void aGameWhereAGameModeHasNotBeenChosen() {
        gameEngine = new GameEngine();
    }

    @When("{string} is selected")
    public void isSelected(String mode) {
        gameEngine.selectGameMode(GameModes.valueOf(mode));
    }

    @Then("the first level has been loaded into the game engine")
    public void theFirstLevelHasBeenLoadedIntoTheGameEngine() {
        Assert.assertEquals(gameEngine.getLevel(),PredefinedLevels.getPredefinedLevels().get(0));
    }

    @When("{string} is selected with {string} difficulty")
    public void isSelectedWithDifficulty(String mode, String difficulty) {
        gameEngine.selectGameMode(GameModes.valueOf(mode),Difficulty.valueOf(difficulty));
    }
    @Then("a random level of {string} difficulty has been loaded")
    public void aRandomLevelOfDifficultyHasBeenLoaded(String difficulty) {
        Assert.assertEquals(gameEngine.getLevel().getDifficulty(),Difficulty.valueOf(difficulty));
    }

    @Given("a game in {string} on level {int}")
    public void aGameInOnLevel(String mode, int level) {
        gameEngine = new GameEngine();
        gameEngine.setGameMode(GameModes.valueOf(mode));
        gameEngine.setLevel(PredefinedLevels.getPredefinedLevels().get(level-1));
    }

    @And("the game engines board is equal to the solution board of level {int}")
    public void theGameEnginesBoardIsEqualToTheSolutionBoardOfLevel(int level) {
        BoardBuilder builder = new BoardBuilder();
        builder.placeNonRotatablePiece(LaserPiece.class, Orientation.UP, 1, 1);
        builder.placeNonRotatableTargetAndMirrorPiece(true, Orientation.RIGHT, 3, 3);
        builder.placeNonRotatablePiece(DoubleMirror.class,Orientation.LEFT,1,3);
        Board board = builder.build();
        gameEngine.setConfiguration(board);
    }

    @When("the solution is checked")
    public void theSolutionIsChecked() {
        GameModeStatusCode response = gameEngine.checkLevel(gameEngine.getGameMode());
    }

    @Then("the level after level {int} has been loaded")
    public void theLevelAfterLevelHasBeenLoaded(int level) {
        Assert.assertEquals(gameEngine.getLevel(),PredefinedLevels.getPredefinedLevels().get(level));
    }

    @Then("a state of {string} has been raised")
    public void aStateOfHasBeenRaised(String state) {
        GameModeStatusCode expected = GameModeStatusCode.valueOf(state);
        Assert.assertEquals(expected,response);
    }

    @Given("a game in {string} on the final level")
    public void aGameInOnTheFinalLevel(String mode) {
        gameEngine = new GameEngine();
        gameEngine.setGameMode(GameModes.valueOf(mode));
        gameEngine.setLevel(PredefinedLevels.getPredefinedLevels().get(PredefinedLevels.getPredefinedLevels().size()-1));
    }

    @And("the game engines board is equal to the solution board of the final level")
    public void theGameEnginesBoardIsEqualToTheSolutionBoardOfTheFinalLevel() {
        BoardBuilder builder = new BoardBuilder();
        builder.placeNonRotatableTargetAndMirrorPiece(true, Orientation.DOWN, 1, 3);
        builder.placeNonRotatableTargetAndMirrorPiece(true, Orientation.UP, 2, 2);
        builder.placeNonRotatableTargetAndMirrorPiece(false, Orientation.DOWN, 2, 4);
        builder.placeNonRotatableTargetAndMirrorPiece(false, Orientation.LEFT, 3, 5);
        builder.placeNonRotatableTargetAndMirrorPiece(false, Orientation.DOWN, 4, 0);

        builder.placeNonRotatablePiece(LaserPiece.class, Orientation.RIGHT, 0, 0);
        builder.placeNonRotatablePiece(BeamSplitter.class,Orientation.RIGHT,1, 1);
        builder.placeNonRotatablePiece(BeamSplitter.class,Orientation.RIGHT,1, 0);
        builder.placeNonRotatablePiece(DoubleMirror.class,Orientation.LEFT,3, 3);

        Board board = builder.build();
        gameEngine.setConfiguration(board);
    }


    @And("the game engines board is not equal to the solution board of level {int}")
    public void theGameEnginesBoardIsNotEqualToTheSolutionBoardOfLevel(int level) {
        gameEngine.setConfiguration(new Board());
    }

    @And("the game engines number of lives is {int}")
    public void theGameEnginesNumberOfLivesIs(int lives) {
        gameEngine.setLives(lives);
    }

    @And("the game engine has {int} lives")
    public void theGameEngineHasLives(int lives) {
        Assert.assertEquals(gameEngine.getLives(),lives);
    }

    @Then("the level {int} has been reloaded into the game engine")
    public void theLevelHasBeenReloadedIntoTheGameEngine(int level) {
        Assert.assertEquals(gameEngine.getLevel(),PredefinedLevels.getPredefinedLevels().get(level-1));
    }

    @And("the game engines number of lives is decreased by {int}")
    public void theGameEnginesNumberOfLivesIsDecreasedBy(int lives) {
        int prevLives = gameEngine.getLives();
        gameEngine.decreaseLives(lives);
        Assert.assertEquals(gameEngine.getLives(),prevLives-lives);
    }

    @And("the level is not the final level")
    public void theLevelIsNotTheFinalLevel() {
        Assert.assertNotSame(gameEngine.getLevel(),PredefinedLevels.getPredefinedLevels().get(PredefinedLevels.getPredefinedLevels().size()-1));
    }
}
