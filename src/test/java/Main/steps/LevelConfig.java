package Main.steps;

import Main.Board;
import Main.GameEngine;
import Main.Level.Level;
import Main.Level.PredefinedLevels;
import Main.Pieces.Piece;
import Main.Pieces.TargetPiece;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;
import java.util.ArrayList;
import java.util.List;

public class LevelConfig {
    Level l1;
    GameEngine g1 = new GameEngine();
    List<Piece> inv1 = new ArrayList<>();
    List<Piece> loadedInv = new ArrayList<>();
    Board initBoard = new Board();
    Board solBoard = new Board();
    Piece p1 = new TargetPiece();
    Piece p2 = new TargetPiece();

    @Given("level{int} from the game")
    public void levelFromTheGame(int level) {
        l1 = new Level(new Board(), new Board(), new ArrayList<>(), 5);
    }

    @When("the player tries to choose level{int}")
    public void thePlayerTriesToChooseLevel(int level) {
        g1.setLevel(l1);
    }

    @Then("the game engines level has level{int}s inventory")
    public void theGameEnginesLevelHasLevelSInventory(int level) {
        Assert.assertEquals(g1.getLevel().getInventory(),l1.getInventory());
    }

    @And("the game engines level has level{int}s initial board")
    public void theGameEnginesLevelHasLevelSInitialBoard(int level) {
        Assert.assertEquals(g1.getLevel().getInitialBoard(),l1.getInitialBoard());
    }

    @And("the game engines level has level{int}s solution board")
    public void theGameEnginesLevelHasLevelSSolutinoBoard(int level) {
        Assert.assertEquals(g1.getLevel().getSolutionBoard(),l1.getSolutionBoard());
    }

    @And("the game engines level has the same amount of target pieces as level{int}")
    public void theGameEnginesLevelHasTheSameAmountOfTargetPiecesAsLevel(int level) {
        Assert.assertEquals(g1.getLevel().getTargetPiecesToHit(),l1.getTargetPiecesToHit());
    }
}