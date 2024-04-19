package Main.steps;

import Main.Board;
import Main.Level.Level;
import Main.MoveStatusCode;
import Main.Orientation;
import Main.Pieces.Piece;
import Main.Pieces.PieceFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import static Main.Difficulty.EASY;

public class MovePiece {
    private Level level;
    private Board board;
    private final Map<String, Piece> pieceMap = new HashMap<>();
    private MoveStatusCode response;

    private Piece piece;

    private Orientation rotationCode;

    @Given("a level with an empty board")
    public void aLevelWithAnEmptyBoard() {
        board = new Board();
        level = new Level(board, new Board(), new ArrayList<>(), 1, EASY);
    }

    @And("a {string} in the inventory")
    public void aInTheInventory(String pieceKey) {
        //TODO: Ask how to make piece a Piece object
        piece = PieceFactory.StringToPiece(pieceKey, true, true, true);
        pieceMap.put(pieceKey, piece);
        level.addPieceToInventory(piece);
    }

    @When("player tries to place the {string} at board position x = {int}, y = {int}")
    public void playerTriesToPlaceTheAtBoardPositionXY(String pieceStr, int x, int y) {
        response = level.getInitialBoard().placePiece(piece, x, y);
    }

    @Then("The board has the {string} at position x = {int}, y = {int}")
    public void theBoardHasTheAtPositionXY(String pieceKey, int x, int y) {
        Class<? extends Piece> pieceFromBoardType = board.getPiece(x, y).getClass();
        Class<? extends Piece> expectedType = PieceFactory.StringToPiece(pieceKey, true, true, true).getClass();
        Assert.assertEquals(expectedType, pieceFromBoardType);
    }

    @And("a movable {string} placed at board position x = {int}, y = {int}")
    public void aMovablePlacedAtBoardPositionXY(String pieceKey, int x, int y) {
        piece = PieceFactory.StringToPiece(pieceKey, true, true, true);
        pieceMap.put(pieceKey, piece);
        board.placePiece(piece, x, y);
    }

    @And("a non-movable {string} placed at board position x = {int}, y = {int}")
    public void aNonMovablePlacedAtBoardPositionXY(String pieceKey, int x, int y) {
        piece = PieceFactory.StringToPiece(pieceKey, false, true, true);
        board.placePiece(piece, x, y);
    }

    @And("The board does not have a piece at position x = {int}, y = {int}")
    public void theBoardDoesNotHaveAPieceAtPositionXY(int x, int y) {
        Assert.assertNull(board.getPiece(x, y));
    }

    @Then("a status of {string} has been raised")
    public void aStatusOfHasBeenRaised(String error) {
        MoveStatusCode expectedResponse = MoveStatusCode.valueOf(error);
        Assert.assertEquals(expectedResponse, response);
    }

    @Then("a response message has been returned with the statement {string}")
    public void aResponseMessageHasBeenReturnedWithTheStatement(String error) {
        MoveStatusCode expectedResponse = MoveStatusCode.valueOf(error);
        Assert.assertEquals(expectedResponse, response);
    }

    @And("a non-rotatable {string} with orientation {string} at board position x = {int}, y = {int}")
    public void aNonRotatableWithOrientationAtBoardPositionXY(String pieceKey, String orientation, int x, int y) {
        rotationCode = Orientation.valueOf(orientation);
        piece = PieceFactory.StringToPiece(pieceKey, true, false, true);
        board.placePiece(piece, rotationCode, x, y);
    }

    @When("player tries to rotate the {string} to orientation {string}")
    public void playerTriesToRotateTheToOrientation(String pieceKey, String orientation) {
        rotationCode = Orientation.valueOf(orientation);
        response = board.rotatePiece(piece, rotationCode);
    }

    @And("a rotatable {string} placed at board position x = {int}, y = {int} with orientation {string}")
    public void aRotatablePlacedAtBoardPositionXYWithOrientation(String pieceKey, int x, int y, String orientationString) {
        Orientation orientation = Orientation.valueOf(orientationString);
        piece = PieceFactory.StringToPiece(pieceKey, true, true, true);
        board.placePiece(piece, orientation, x, y);
    }

    @When("player rotates the {string} to orientation {string}")
    public void playerRotatesTheToOrientation(String pieceKey, String orientationString) {
        Orientation orientation = Orientation.valueOf(orientationString);
        response = board.rotatePiece(piece, orientation);
    }

    @Then("{string} has orientation {string}")
    public void hasOrientation(String pieceKey, String orientationString) {
        Orientation orientation = Orientation.valueOf(orientationString);
        Assert.assertEquals(orientation, board.getOrientationOf(piece));

    }
}
