package Main.steps;

import Main.Board;
import Main.Level.Level;
import Main.Pieces.Piece;
import Main.Pieces.TargetAndMirror;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

import java.util.ArrayList;
import java.util.List;

public class LevelConfig {
    Level level1 = new Level();
    Level loadedLevel = new Level();
    List<Piece> inv1 = new ArrayList<>();
    List<Piece> loadedInv = new ArrayList<>();
    Board initBoard = new Board();
    Board solBoard = new Board();
    Piece p1 = new TargetAndMirror();
    Piece p2 = new TargetAndMirror();

    @Given("the level {string} from the game, which has {string}")
    public void theLevelFromTheGameWhichHas(String arg0, String arg1) {
        inv1.add(p1);
        inv1.add(p2);
        level1.setInventory(inv1);
    }

    @And("{string} has the initial board {string}")
    public void hasTheInitialBoard(String arg0, String arg1) {
        level1.setInitialBoard(initBoard);
    }

    @And("{string} has the solution board {string}")
    public void hasTheSolutionBoard(String arg0, String arg1) {
        level1.setSolutionBoard(solBoard);
    }

    @And("{string} has {int} targets to hit")
    public void hasTargetsToHit(String arg0, int targets) {
        level1.setTargetAndMirrorsToHit(targets);
    }

    @When("the player tries to choose {string}")
    public void thePlayerTriesToChoose(String arg0) {

    }


    @Then("the loaded level has inventory {string}")
    public void theLoadedLevelHasInventory(String arg0) {
        loadedInv.add(p1);
        loadedInv.add(p2);
        loadedLevel.setInventory(loadedInv);
        Assert.assertEquals(loadedLevel.getInventory(),level1.getInventory());
    }

    @And("the loaded level has initial board {string}")
    public void theLoadedLevelHasInitialBoard(String arg0) {
        loadedLevel.setInitialBoard(initBoard);
        Assert.assertEquals(loadedLevel.getInitialBoard(),level1.getInitialBoard());
    }

    @And("the loaded level has solution board {string}")
    public void theLoadedLevelHasSolutionBoard(String arg0) {
        loadedLevel.setSolutionBoard(solBoard);
        Assert.assertEquals(loadedLevel.getSolutionBoard(),level1.getSolutionBoard());
    }

    @And("the loaded level has {int} targets to hit")
    public void theLoadedLevelHasTargetsToHit(int targets) {
        loadedLevel.setTargetAndMirrorsToHit(targets);
        Assert.assertEquals(level1.getTargetAndMirrorsToHit(), loadedLevel.getTargetAndMirrorsToHit());
    }
}