package Main.steps;

import Main.*;
import Main.Boards.Board;
import Main.Boards.SandboxBoard;
import Main.Level.PredefinedSandboxLevels;
import Main.Orientations.Orientation;
import Main.Pieces.Piece;
import Main.Pieces.PieceFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

import static Main.Settings.getSettings;
import static java.lang.Double.parseDouble;
import static org.junit.jupiter.api.Assertions.*;

public class MoveAndRotatePiecesSandbox {

    Board board;
    Piece PIECE_ONE;

    Piece PIECE_TWO;
    MoveStatusCode status;


    @Given("an empty sandbox board q")
    public void anEmptySandboxBoard() {
        board = new SandboxBoard();
    }


    @And("a PIECE_ONE that is of type {string} q")
    public void aPIECE_ONEThatIsOfType(String pieceType) {
        PIECE_ONE = PieceFactory.stringToPiece(pieceType);
    }

    @When("player tries to place PIECE_ONE at board position x={string}, y={string} q")
    public void playerTriesToPlacePIECE_ONEAtBoardPositionXY(String x, String y) {
        Point coordinatesExpected = new Point(parseDouble(x), parseDouble(y));
        status = board.placePiece(PIECE_ONE, coordinatesExpected);
    }

    @Then("a status of {string} has been raised q")
    public void aStatusOfHasBeenRaised(String status1) {

        MoveStatusCode expectedStatus = MoveStatusCodeFactory.StringToMoveStatusCode(status1);
        assertEquals(expectedStatus, status);

    }

    @Then("the board has PIECE_ONE at position x={string}, y={string} q")
    public void theBoardHasPIECE_ONEAtPositionXY(String x, String y) {
        Point coordinatesExpected = new Point(parseDouble(x), parseDouble(y));

        Point coordinatesResult = board.getPositionOfPiece(PIECE_ONE);
        assertEquals(coordinatesExpected.x, coordinatesResult.x);
        assertEquals(coordinatesExpected.y, coordinatesResult.y);

    }


    @And("a PIECE_ONE that is of type {string} that is placed on the board with position x={string}, y={string} q")
    public void aPIECE_ONEThatIsOfTypeThatIsPlacedOnTheBoardWithPositionXY(String pieceType, String x, String y) {
        Point coordinate = new Point(parseDouble(x), parseDouble(y));
        PIECE_ONE = PieceFactory.stringToPiece(pieceType);
        board.placePiece(PIECE_ONE, coordinate);

    }

    @Then("the board does not have PIECE_ONE at position x={string}, y={string} q")
    public void theBoardDoesNotHavePIECE_ONEAtPositionXY(String x, String y) {

        Point coordinatesExpected = new Point(parseDouble(x), parseDouble(y));
        Point coordinatesResult = board.getPositionOfPiece(PIECE_ONE);

        assertNotEquals(coordinatesResult.x, coordinatesExpected.x);
        assertNotEquals(coordinatesResult.y, coordinatesExpected.y);

    }

    @And("a non-moveable PIECE_ONE that is of type {string} that is placed on the board with position x={string}, y={string} q")
    public void aNonMoveablePIECE_ONEThatIsOfTypeThatIsPlacedOnTheBoardWithPositionXY(String pieceType, String x, String y) {
        Point coordinate = new Point(parseDouble(x), parseDouble(y));
        PIECE_ONE = PieceFactory.stringToPieceNonMoveablePiece(pieceType);
        status = board.placePiece(PIECE_ONE, coordinate);

    }

    @And("a PIECE_TWO that is a type of {string} on position x={string}, y={string} q")
    public void aPIECE_TWOThatIsATypeOfOnPositionXY(String pieceType, String x, String y) {
        Point coordinate = new Point(parseDouble(x), parseDouble(y));
        PIECE_TWO = PieceFactory.stringToPiece(pieceType);
        board.placePiece(PIECE_TWO, coordinate);
    }

    @Then("the board has PIECE_TWO on position x={string}, y={string} q")
    public void theBoardHasPIECE_TWOOnPositionXY(String x, String y) {
        Point coordinatesExpected = new Point(parseDouble(x), parseDouble(y));

        Point coordinatesResult = board.getPositionOfPiece(PIECE_TWO);
        assertEquals(coordinatesExpected.x, coordinatesResult.x);
        assertEquals(coordinatesExpected.y, coordinatesResult.y);


    }

    @And("a PIECE_ONE that is of type {string} that is placed on the board with position x={string}, y={string} and with orientation = {string} q")
    public void aPIECE_ONEThatIsOfTypeThatIsPlacedOnTheBoardWithPositionXYAndWithOrientation(String pieceType, String x, String y, String orientation) {

        PIECE_ONE = PieceFactory.stringToPiece(pieceType);
        Point coordinate = new Point(parseDouble(x), parseDouble(y));
        board.placePiece(PIECE_ONE, new Orientation(parseDouble(orientation)), coordinate);


    }

    @When("player tries to rotate PIECE_ONE by {string} degrees q")
    public void playerTriesToRotatePIECE_ONEByDegrees(String orientation) {
        status = board.rotatePiece(PIECE_ONE, new Orientation(parseDouble(orientation)));
    }

    @Then("PIECE_ONE has been rotated by {string} degrees q")
    public void piece_oneHasBeenRotatedByDegrees(String orientation) {

        Orientation orientationExpected = new Orientation(parseDouble(orientation));
        Orientation orientationResult = board.getOrientationOf(PIECE_ONE);


        assertEquals(orientationResult.degrees, orientationExpected.degrees);

    }

    @And("a non-rotatable PIECE_ONE that is of type {string} that is placed on the board with position x={string}, y={string} and with orientation = {string} q")
    public void aNonRotatablePIECE_ONEThatIsOfTypeThatIsPlacedOnTheBoardWithPositionXYAndWithOrientation(String pieceType, String x, String y, String orientation) {


        PIECE_ONE = PieceFactory.stringToPieceNonRotatablePiece(pieceType);
        Point coordinate = new Point(parseDouble(x), parseDouble(y));
        board.placePiece(PIECE_ONE, new Orientation(parseDouble(orientation)), coordinate);


    }

    @Then("PIECE_ONE has still has a orientation of {string} q")
    public void piece_oneHasStillHasAOrientationOf(String orientation) {

        Orientation orientationExpected = new Orientation(parseDouble(orientation));
        Orientation orientationResult = board.getOrientationOf(PIECE_ONE);

        assertEquals(orientationResult.degrees, orientationExpected.degrees);

    }

    @Then("PIECE_ONE has no orientation q")
    public void piece_oneHasNoOrientation() {
        Orientation result = board.getOrientationOf(PIECE_ONE);
        assertNull(result);

    }


    @Then("then PIECE_ONE has not been placed on the board q")
    public void thenPIECE_ONEHasNotBeenPlacedOnTheBoard() {
        assertNull(board.getPositionOfPiece(PIECE_ONE));

    }

    @Given("standard test settings q")
    public void standardTestSettings() {
        getSettings().testSettings();

    }

    @Given("predefined level {int}")
    public void predefinedLevel(int levelNum) {
        board = PredefinedSandboxLevels.getPredefinedSandboxLevels().get(levelNum - 1).getInitialBoard();
    }

    @When("player tries to remove the peice at position x={double}, y={double}")
    public void playerTriesToRemoveThePeiceAtPositionXY(double x, double y) {
        board.removePieceAt(x, y);
    }

    @Then("there is no piece at position x={double}, y={double}")
    public void thereIsNoPieceAtPositionXY(double x, double y) {
        Assert.assertNull(board.getPiece(x,y));
    }
}
