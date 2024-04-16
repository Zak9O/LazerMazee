import Main.Board;
import Main.GameEngine;
import Main.Level.Level;
import Main.Pieces.TargetAndMirror;
import Main.Pieces.Piece;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LevelConfiguration {
    Level level;
    List<Piece> inv = new ArrayList<Piece>();
    GameEngine gameEngine = new GameEngine();
    Board initBoard;
    Board solBoard;

    public void setLevel(Level level) {
        this.level = level;
    }

    private Map<String, Board> boardMap = new HashMap<>();

    @Given("a level with a levelInventory {string}")
    public void aLevelWithALevelInventory(String inventory) {
        inv.add(new TargetAndMirror());
        inv.add(new TargetAndMirror());
        initBoard = new Board();
        solBoard = new Board();
        level = new Level(initBoard, solBoard, inv, 1);
        level.setInventory(inv);
    }

    @When("the player tries to choose the level")
    public void thePlayerTriesToChooseTheLevel() {
        gameEngine.setLevel(level);
    }

    @Then("the Game Engines has inventory {string}")
    public void theGameEnginesHasInventory(String inventory) {
        Assert.assertEquals(inv,gameEngine.getLevel().getInventory());
    }

    @Given("a level with an initialBoard {string}")
    public void aLevelWithAnInitialBoard(String initialBoard) {
        initBoard = new Board();
        solBoard = new Board();
        level = new Level(initBoard, solBoard, inv, 1);
        boardMap.put(initialBoard, initBoard);
        level.setInitialBoard(boardMap.get(initialBoard));
    }

    @Then("the Game Engines has initialBoard {string}")
    public void theGameEnginesHasInitialBoard(String initialBoard) {
        Assert.assertEquals(initBoard ,boardMap.get(initialBoard));
    }

    @Given("a level with the solutionBoard {string}")
    public void aLevelWithTheSolutionBoard(String solutionBoard) {
        initBoard = new Board();
        solBoard = new Board();
        level = new Level(initBoard, solBoard, inv, 1);
        boardMap.put(solutionBoard, solBoard);
        level.setSolutionBoard(boardMap.get(solutionBoard));
    }

    @Then("the Game Engines solutionBoard is {string}")
    public void theGameEnginesSolutionBoardIs(String solutionBoard) {
        Assert.assertEquals(solBoard ,boardMap.get(solutionBoard));
    }

    @Given("a level with {int} pieces to hit")
    public void aLevelWithPiecesToHit(int TargetAndMirrors) {
        initBoard = new Board();
        solBoard = new Board();
        level = new Level(initBoard, solBoard, inv, 5);
        level.setTargetAndMirrorsToHit(TargetAndMirrors);
    }

    @Then("the Game Engines pieces to hit is {int}")
    public void theGameEnginesPiecesToHitIs(int TargetAndMirrors) {
        Assert.assertEquals(TargetAndMirrors, level.getTargetAndMirrorsToHit());
    }
}
