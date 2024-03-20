import Exceptions.PieceIsFixedException;
import Main.*;
import com.sun.org.apache.xpath.internal.operations.Bool;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.ht.Le;

import java.util.ArrayList;
import java.util.List;

public class MovePiece {
    
    private final GameEngine gameEngine = new GameEngine();
    private Boolean illegalMove = false;
    
    @Given("a level with an empty board and a piece in the inventory")
    public void aLevelWithAnEmptyBoardAndAPieceInTheInventory() {
        Board board = new Board();
        List<Piece> inventory = new ArrayList<>();
        inventory.add(new Piece());
        Level level = new Level(board, inventory);
        gameEngine.setLevel(level);
    }

    @When("player sets that piece at board position x = {int}, y = {int}")
    public void playerSetsThatPieceAtBoardPositionXY(int arg0, int arg1) {
        Piece inventoryPiece = gameEngine.getInventory().get(0);        
        gameEngine.placePiece(inventoryPiece, arg0, arg1);
    }

    @Then("save that piece at board position x = {int}, y = {int}")
    public void saveThatPieceAtBoardPositionXY(int arg0, int arg1) {
        assert gameEngine.getBoard().getPiece(arg0, arg1) != null;
    }

    @And("a moveable piece placed at board position x = {int}, y = {int}")
    public void aMoveablePiecePlacedAtBoardPositionXY(int arg0, int arg1) {
        gameEngine.getBoard().placePiece(new Piece(), arg0, arg1);
    }

    @When("player moves that piece to board position x = {int}, y = {int}")
    public void playerMovesThatPieceToBoardPositionXY(int arg0, int arg1) {
        try {
            gameEngine.getBoard().movePiece(0, 0, arg0, arg1);
        } catch (PieceIsFixedException e) {
            illegalMove = true;
        }
    }
    

    @And("a non-moveable piece on the board at position x = {int}, y = {int}")
    public void aNonMoveablePieceOnTheBoardAtPositionXY(int arg0, int arg1) {
        gameEngine.getBoard().placeFixedPiece(new Piece(), arg0, arg1);
    }

    @When("Player tries to move that piece")
    public void playerTriesToMoveThatPiece() {
        try {
            gameEngine.getBoard().movePiece(0, 0, 1, 1);
        } catch (PieceIsFixedException e) {
            illegalMove = true;
        }
    }

    @Then("alert the player that piece is non-moveable")
    public void alertThePlayerThatPieceIsNonMoveable() {
        assert illegalMove;
        System.out.println("Tried to move non-movable piece");
    }

}
