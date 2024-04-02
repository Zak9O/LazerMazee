
import Main.*;
import Main.Pieces.LazerPiece;
import Main.Pieces.MirrorPiece;
import Main.Pieces.Piece;
import Main.Pieces.TargetPiece;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;




public class ShootLazer {

    Level level = new Level();
    Board initboard = level.getInitialBoard();

    int targetPiecesToHit = level.getTargetPiecesToHit();



    @Given("an empty initial board")
    public void anEmptyInitialBoard() {
        Board initboard;
    }

    @And("a LazerPiece with orientation = {string} and with position x = {int}, y = {int}")
    public void aLazerPieceWithOrientationAndWithPositionXY(Orientation orientation, int x, int y) {
        Piece lazerpiece = new LazerPiece();
        initboard.placePiece(lazerpiece, x, y);
        initboard.rotatePiece(lazerpiece, orientation);

    }

    @And("a {string} with orientation = {string} and with position x = {int}, y = {int}")
    public void aWithOrientationAndWithPositionXY(Piece piece, Orientation orientation, int x, int y) {
        Piece mirrorPiece = new MirrorPiece();
        initboard.placePiece(mirrorPiece, x, y);
        initboard.rotatePiece(mirrorPiece, orientation);
    }

    @And("a TargetPiece with orientation = {string} and with position x = {int}, y = {int}")
    public void aTargetPieceWithOrientationAndWithPositionXY(Piece piece, int x, int y) {
        Piece targetPiece = new TargetPiece();
        initboard.placePiece(targetPiece, x, y);
    }

    @And("x = {int} TargetPieces to be hit")
    public void xTargetPiecesToBeHit(int targetPiecesToHit) {
        this.targetPiecesToHit = targetPiecesToHit;
    }

    @When("LazerPiece is fired")
    public void lazerpieceIsFired() {
        Lazer lazer = new Lazer();
    }

    @Then("a status of {string} has been raised")
    public void aStatusOfHasBeenRaised(String error) {
        MoveStatusCode expectedResponse = MoveStatusCode.valueOf(error);
        Assert.assertEquals(expectedResponse, );
    }

}

