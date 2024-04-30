package Main.steps;

import Main.Boards.StandardBoard;
import Main.Orientations.*;
import Main.Level.Level;
import Main.MoveStatusCode;
import Main.Orientations.Orientation;
import Main.Orientations.OrientationFactory;
import Main.Pieces.Piece;
import Main.Pieces.PieceFactory;
import Main.Point;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

import java.util.ArrayList;

import static Main.Difficulty.EASY;

public class MovePiece {
    private Level level;
    private StandardBoard board;
    private MoveStatusCode response;

    private Piece piece;

    private Orientation rotationCode;

    @Given("a level with an empty board")
    public void aLevelWithAnEmptyBoard() {
        board = new StandardBoard();
        level = new Level(board, new ArrayList<>(), 1, EASY, 1);
    }

    @And("a {string} in the inventory")
    public void aInTheInventory(String pieceKey) {
        piece = PieceFactory.stringToPiece(pieceKey, true, true, true);
        level.addPieceToInventory(piece);
    }

    @When("player tries to place the {string} at board position x = {string}, y = {string}")
    public void playerTriesToPlaceTheAtBoardPositionXY(String pieceStr, String x, String y) {
        response = level.getInitialBoard().placePiece(piece, Double.parseDouble(x), Double.parseDouble(y));
    }

    @Then("The board has the {string} at position x = {string}, y = {string}")
    public void theBoardHasTheAtPositionXY(String pieceKey, String x, String y) {
        Class<? extends Piece> pieceFromBoardType = board.getPiece(Double.parseDouble(x), Double.parseDouble(y)).getClass();
        Class<? extends Piece> expectedType = PieceFactory.stringToPiece(pieceKey, true, true, true).getClass();
        Assert.assertEquals(expectedType, pieceFromBoardType);
    }

    @And("a movable {string} placed at board position x = {string}, y = {string}")
    public void aMovablePlacedAtBoardPositionXY(String pieceKey, String x, String y) {
        piece = PieceFactory.stringToPiece(pieceKey, true, true, true);
        board.placePiece(piece, Double.parseDouble(x), Double.parseDouble(y));
    }

    @And("a non-movable {string} placed at board position x = {string}, y = {string}")
    public void aNonMovablePlacedAtBoardPositionXY(String pieceKey, String x, String y) {
        piece = PieceFactory.stringToPiece(pieceKey, false, true, true);
        board.placePiece(piece, Double.parseDouble(x), Double.parseDouble(y));
    }

    @And("The board does not have a piece at position x = {string}, y = {string}")
    public void theBoardDoesNotHaveAPieceAtPositionXY(String x, String y) {
        Assert.assertNull(board.getPiece(Double.parseDouble(x), Double.parseDouble(y)));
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

    @And("a non-rotatable {string} with orientation {string} at board position x = {string}, y = {string}")
    public void aNonRotatableWithOrientationAtBoardPositionXY(String pieceKey, String orientation, String x, String y) {
        rotationCode = OrientationFactory.enumStringToOrientation(orientation);
        piece = PieceFactory.stringToPiece(pieceKey, true, false, true);
        board.placePiece(piece, rotationCode, Double.parseDouble(x), Double.parseDouble(y));
    }

    @When("player tries to rotate the {string} to orientation {string}")
    public void playerTriesToRotateTheToOrientation(String pieceKey, String orientation) {
        rotationCode = OrientationFactory.enumStringToOrientation(orientation);
        response = board.rotatePiece(piece, rotationCode);
    }

    @And("a rotatable {string} placed at board position x = {string}, y = {string} with orientation {string}")
    public void aRotatablePlacedAtBoardPositionXYWithOrientation(String pieceKey, String x, String y, String orientationString) {
        Orientation orientation = OrientationFactory.enumStringToOrientation(orientationString);
        piece = PieceFactory.stringToPiece(pieceKey, true, true, true);
        board.placePiece(piece, orientation, Double.parseDouble(x), Double.parseDouble(y));
    }

    @When("player rotates the {string} to orientation {string}")
    public void playerRotatesTheToOrientation(String pieceKey, String orientationString) {
        Orientation orientation = OrientationFactory.enumStringToOrientation(orientationString);
        response = board.rotatePiece(piece, orientation);
    }

    @Then("{string} has orientation {string}")
    public void hasOrientation(String pieceKey, String orientationString) {
        Orientation orientation = OrientationFactory.enumStringToOrientation(orientationString);
        Assert.assertEquals(orientation, board.getOrientationOf(piece));

    }

    @When("player removes the piece at board position x = {string}, y = {string}")
    public void playerRemovesThePieceAtBoardPositionXY(String x, String y) {
        board.removePieceAt(Double.parseDouble(x), Double.parseDouble(y));
    }

    @When("player checks if the tile at board position x = {double}, y = {double} is occupied")
    public void playerChecksIfTheTileAtBoardPositionXYIsOccupied(double x, double y) {
        if (board.isOccupied(new Point(x,y))) response = MoveStatusCode.OccupiedPosition;
    }
}
