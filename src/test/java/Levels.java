import Main.Board;
import Main.GameEngine;
import Main.Level;
import Main.Pieces.MirrorPiece;
import Main.Pieces.Piece;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Levels {
    Level level;
    List<Piece> inv = new ArrayList<Piece>();
    GameEngine game = new GameEngine();
    Board initBoard;
    Board solBoard;

    private Map<String, Board> boardMap = new HashMap<>();

    @Given("a level with a levelInventory {string}")
    public void aLevelWithALevelInventory(String inventory) {
        level = new Level();
        inv.add(new MirrorPiece());
        inv.add(new MirrorPiece());
        level.setInventory(inv);
    }

    @When("the player tries to choose the level")
    public void thePlayerTriesToChooseTheLevel() {
        game.setLevel(level);
    }

    @Then("the Game Engines has inventory {string}")
    public void theGameEnginesHasInventory(String inventory) {
        Assert.assertEquals(inv,game.getLevel().getInventory());
    }

    @Given("a level with an initialBoard {string}")
    public void aLevelWithAnInitialBoard(String initialBoard) {
        level = new Level();
        initBoard = new Board();
        boardMap.put(initialBoard, initBoard);
        level.setInitialBoard(boardMap.get(initialBoard));
    }

    @Then("the Game Engines has initialBoard {string}")
    public void theGameEnginesHasInitialBoard(String initialBoard) {
        Assert.assertEquals(initBoard ,boardMap.get(initialBoard));
    }

    @Given("a level with the solutionBoard {string}")
    public void aLevelWithTheSolutionBoard(String solutionBoard) {
        level = new Level();
        solBoard = new Board();
        boardMap.put(solutionBoard, solBoard);
        level.setSolutionBoard(boardMap.get(solutionBoard));
    }

    @Then("the Game Engines solutionBoard is {string}")
    public void theGameEnginesSolutionBoardIs(String solutionBoard) {
        Assert.assertEquals(solBoard ,boardMap.get(solutionBoard));
    }

    @Given("a level with {int} pieces to hit")
    public void aLevelWithPiecesToHit(int targetPieces) {
        level = new Level();
        level.setTargetPiecesToHit(targetPieces);
    }

    @Then("the Game Engines pieces to hit is {int}")
    public void theGameEnginesPiecesToHitIs(int targetPieces) {
        Assert.assertEquals(targetPieces, level.getTargetPiecesToHit());
    }
}
