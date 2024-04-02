import Main.Board;
import Main.Level;
import Main.MoveStatusCode;
import Main.Orientation;
import Main.Pieces.MirrorPiece;
import Main.Pieces.Piece;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class MovePiece {
    private Level level;
    private Board board;
    private final Map<String, Piece> pieceMap = new HashMap<>();
    private MoveStatusCode response;

    @Given("a level with an empty board")
    public void aLevelWithAnEmptyBoard() {
        level = new Level(new Board(), new Board(), new ArrayList<>(), 1);
        level.setInitialBoard(new Board());
        board = level.getInitialBoard();
    }

    @And("a {string} in the inventory")
    public void aInTheInventory(String pieceKey) {
        //TODO: Ask how to make piece a Piece object
        pieceMap.put(pieceKey, new MirrorPiece(true, true));
        level.addPieceToInventory(pieceMap.get(pieceKey));
    }

    @When("player tries to place the {string} at board position x = {int}, y = {int}")
    public void playerTriesToPlaceTheAtBoardPositionXY(String pieceStr, int x, int y) {
        Piece piece = pieceMap.get(pieceStr);
        response = board.placePiece(piece, x, y);
    }

    @Then("The board has the {string} at position x = {int}, y = {int}")
    public void theBoardHasTheAtPositionXY(String pieceKey, int x, int y) {
        Piece pieceFromBoard = board.getPiece(x, y);
        Piece piece = pieceMap.get(pieceKey);
        Assert.assertEquals(piece, pieceFromBoard);
    }

    @And("a movable {string} placed at board position x = {int}, y = {int}")
    public void aMovablePlacedAtBoardPositionXY(String pieceKey, int x, int y) {
        pieceMap.put(pieceKey, new MirrorPiece(true, true));
        board.placePiece(pieceMap.get(pieceKey), x, y);
    }

    @And("a non-movable {string} placed at board position x = {int}, y = {int}")
    public void aNonMovablePlacedAtBoardPositionXY(String pieceKey, int x, int y) {
        pieceMap.put(pieceKey, new MirrorPiece(false, true));
        board.placePiece(pieceMap.get(pieceKey), x, y);
    }

    @And("The board does not have a piece at position x = {int}, y = {int}")
    public void theBoardDoesNotHaveAPieceAtPositionXY(int x, int y) {
        Assert.assertNull(board.getPiece(x, y));
    }

    @Then("a status of {string} has been raised")
    public void aStatusOfHasBeenRaised(String error) {
        MoveStatusCode expectedResponse = MoveStatusCode.valueOf(error);
        System.out.println(response);
        Assert.assertEquals(expectedResponse, response);
    }

    @Then("a response message has been returned with the statement {string}")
    public void aResponseMessageHasBeenReturnedWithTheStatement(String error) {
        MoveStatusCode expectedResponse = MoveStatusCode.valueOf(error);
        Assert.assertEquals(expectedResponse, response);
    }

    @And("a non-rotatable {string} with orientation {string} at board position x = {int}, y = {int}")
    public void aNonRotatableWithOrientationAtBoardPositionXY(String pieceKey, String orientation, int x, int y) {
        Orientation rotationCode = Orientation.valueOf(orientation);
        pieceMap.put(pieceKey, new MirrorPiece(true, false));
        Piece piece = pieceMap.get(pieceKey);
        board.placePiece(piece, x, y);
        board.rotatePiece(piece, rotationCode);
    }

    @When("player tries to rotate the {string} to orientation {string}")
    public void playerTriesToRotateTheToOrientation(String pieceKey, String orientation) {
        Orientation rotationCode = Orientation.valueOf(orientation);
        Piece piece = pieceMap.get(pieceKey);
        response = board.rotatePiece(piece, rotationCode);
    }

    @And("a rotatable {string} placed at board position x = {int}, y = {int} with orientation {string}")
    public void aRotatablePlacedAtBoardPositionXYWithOrientation(String pieceKey, int x, int y, String orientationString) {
        Orientation orientation = Orientation.valueOf(orientationString);
        pieceMap.put(pieceKey, new MirrorPiece(true, true));
        Piece piece = pieceMap.get(pieceKey);
        board.placePiece(piece, x, y);
        board.rotatePiece(piece, orientation);
    }

    @When("player rotates the {string} to orientation {string}")
    public void playerRotatesTheToOrientation(String pieceKey, String orientationString) {
        Orientation orientation = Orientation.valueOf(orientationString);
        Piece piece = pieceMap.get(pieceKey);
        response = board.rotatePiece(piece, orientation);
    }

    @Then("{string} has orientation {string}")
    public void hasOrientation(String pieceKey, String orientationString) {
        Piece piece = pieceMap.get(pieceKey);
        Orientation orientation = Orientation.valueOf(orientationString);
        Assert.assertEquals(orientation, board.getOrientationOf(piece));
    }
}
