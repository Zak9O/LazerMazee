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
import java.util.List;

public class Levels {
    Level level = new Level();
    List<Piece> inv = new ArrayList<Piece>();
    GameEngine game = new GameEngine();
    Board initBoard = new Board();

    @Given("a level with a levelInventory {string}")
    public void aLevelWithALevelInventory(String inventory) {
        inv.add(new MirrorPiece());
        inv.add(new MirrorPiece());
        level.setInventory(inv);
    }

    @When("the player tries to choose the level")
    public void thePlayerTriesToChooseTheLevel() {
        game.setInventory(inv);
    }

    @Then("the Game Engines has inventory {string}")
    public void theGameEnginesHasInventory(String inventory) {
        Assert.assertEquals(inv,game.getInventory());
    }

    @Given("a level with an initialBoard {string}")
    public void aLevelWithAnInitialBoard(String initialBoard) {
        level.setInitialBoard(initialBoard);
    }
}
