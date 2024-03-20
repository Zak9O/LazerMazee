import Main.Board;
import Main.Level;
import Main.Piece;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.ArrayList;

public class Levels {
    
    private Level level;
    private boolean levelIsChosen;
    @Given("a level where a rotateable piece must be placed at {int}, {int}")
    public void aLevelWhereARotateablePieceMustBePlacedAt(int arg0, int arg1) {
    }

    @When("level is chosen")
    public void levelIsChosen() {
        levelIsChosen = true;
    }

    @Then("give the player a board with a rotateable piece fixed at {int}, {int}")
    public void giveThePlayerABoardWithARotateablePieceFixedAt(int x, int y) {
        Board board = new Board();
        board.placePiece(new Piece(true, false), x, y);
        level = new Level(board, new ArrayList<>());
    }

    @Given("a level where a non-rotateable piece must be placed at {int}, {int}")
    public void aLevelWhereANonRotateablePieceMustBePlacedAt(int x, int y) {
        Board board = new Board();
        board.placePiece(new Piece(false,false), x, y);
        level = new Level(board, new ArrayList<>());
    }

    @Then("give the player a board with a non-rotateable piece fixed at {int}, {int}")
    public void giveThePlayerABoardWithANonRotateablePieceFixedAt(int arg0, int arg1) {
        level.getBoard();
    }

    @Given("a level which has a piece the player can move")
    public void aLevelWhichHasAPieceThePlayerCanMove() {
        ArrayList<Piece> inventory = new ArrayList<>();
        inventory.add(new Piece(true, true));
        level = new Level(new Board(), inventory);
    }

    @Then("give the player the piece in his inventory")
    public void giveThePlayerThePieceInHisInventory() {
        level.getBoard();
    }
}
