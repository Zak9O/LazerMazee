import Main.*;
import Main.Pieces.MirrorPiece;
import Main.Pieces.Piece;

import io.cucumber.java.en.And;
import io.cucumber.java.en.When;

import java.util.HashMap;
import java.util.Map;

public class RotatePiece {

    private Level level;
    private Board board;
    private Map<String, Piece> pieceMap = new HashMap<>();
    private RotationStatusCode response;
    private Orientation orientation;

/*
    @Given("a level with an empty board")
    public void aLevelWithAnEmptyBoard() {
        level = new Level(new Board());
        board = level.getBoard();
    }
*/

    @And("a non-rotatable {string} with orientation {string} at board position x = {int}, y = {int}")
    public void aNonRotatableWithOrientationAtBoardPositionXY(String pieceKey, String orientation, int x, int y) {
        Orientation rotationCode = Orientation.valueOf(orientation);
        pieceMap.put(pieceKey, new MirrorPiece(true, true, rotationCode));
        System.out.println(board);
        board.placePiece(pieceMap.get(pieceKey), x, y);
    }

    @When("player tries to rotate the {string} to orientation {string}")
    public void playerTriesToRotateTheToOrientation(String pieceKey, String orientation) {
        Orientation rotationCode = Orientation.valueOf(orientation);
        board.rotatePiece(rotationCode);
    }
/*
    @Then("a status of {string} has been raised")
    public void aStatusOfHasBeenRaised(String error) {
        RotationStatusCode expectedResponse = RotationStatusCode.valueOf(error);
        Assert.assertEquals(expectedResponse, response);
    }
*/
}