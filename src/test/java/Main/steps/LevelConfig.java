package Main.steps;

import Main.GameEngine;
import Main.Level.Level;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;
import Main.Level.PredefinedLevels;

public class LevelConfig {
    Level l1;
    GameEngine g1 = new GameEngine();

    @Given("level{int} from the game")
    public void levelFromTheGame(int level) {
        l1 = PredefinedLevels.getPredefinedLevels().get(level-1);
    }
    @When("the player tries to choose the level")
    public void thePlayerTriesToChooseTheLevel() {
        g1.setLevel(l1);
    }
    @Then("the game engines level has the levels inventory")
    public void theGameEnginesLevelHasTheLevelsInventory() {
        Assert.assertEquals(g1.getLevel().getInventory(),l1.getInventory());
    }

    @And("the game engines level has the levels initial board")
    public void theGameEnginesLevelHasTheLevelsInitialBoard() {
        Assert.assertEquals(g1.getLevel().getInitialBoard(),l1.getInitialBoard());
    }

    @And("the game engines level has the levels solution board")
    public void theGameEnginesLevelHasTheLevelsSolutionBoard() {
        Assert.assertEquals(g1.getLevel().getSolutionBoard(),l1.getSolutionBoard());
    }

    @And("the game engines level has the same amount of target pieces as the level")
    public void theGameEnginesLevelHasTheSameAmountOfTargetPiecesAsTheLevel() {
        Assert.assertEquals(g1.getLevel().getTargetsToHit(),l1.getTargetsToHit());
    }
}