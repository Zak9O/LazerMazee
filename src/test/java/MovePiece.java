import Main.Board;
import Main.GameEngine;
import Main.Level;
import Main.Piece;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.cucumber.java.ht.Le;

import java.util.ArrayList;
import java.util.List;

public class MovePiece {
    
    private final GameEngine gameEngine = new GameEngine();
    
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
    }

    @And("a moveable piece placed at board position x = {int}, y = {int}")
    public void aMoveablePiecePlacedAtBoardPositionXY(int arg0, int arg1) {
    }

    @When("player moves that piece to board position x = {int}, y = {int}")
    public void playerMovesThatPieceToBoardPositionXY(int arg0, int arg1) {
    }

    @And("a non-moveable piece on the board at position x = {int}, y = {int}")
    public void aNonMoveablePieceOnTheBoardAtPositionXY(int arg0, int arg1) {
    }

    @When("player tries to move that piece")
    public void playerTriesToMoveThatPiece() {
    }

    @Then("alert the player that piece is non-moveable")
    public void alertThePlayerThatPieceIsNonMoveable() {
    }

    @When("player moves that piece to board position “out of bounds”")
    public void playerMovesThatPieceToBoardPositionOutOfBounds() {
    }

    @Then("alert the player that piece was moved “out of bounds”")
    public void alertThePlayerThatPieceWasMovedOutOfBounds() {
    }

    @And("a moveable piece A placed at board position x = {int}, y = {int}")
    public void aMoveablePieceAPlacedAtBoardPositionXY(int arg0, int arg1) {
    }

    @And("a another piece B placed at board position x = {int}, y = {int}")
    public void aAnotherPieceBPlacedAtBoardPositionXY(int arg0, int arg1) {
    }

    @When("player moves piece A to board position x = {int}, y = {int}")
    public void playerMovesPieceAToBoardPositionXY(int arg0, int arg1) {
    }

    @Then("alert the player that piece was move to an occipied board position")
    public void alertThePlayerThatPieceWasMoveToAnOccipiedBoardPosition() {
    }

    @And("a movable piece from the player's inventory")
    public void aMovablePieceFromThePlayerSInventory() {
    }

    @When("player attempts to place the piece on an already occupied board position x = {int}, y = {int}")
    public void playerAttemptsToPlaceThePieceOnAnAlreadyOccupiedBoardPositionXY(int arg0, int arg1) {
    }

    @And("a moveable piece placed from player’s inventory")
    public void aMoveablePiecePlacedFromPlayerSInventory() {
    }

}
