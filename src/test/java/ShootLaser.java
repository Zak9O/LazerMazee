
import Main.*;
import Main.Pieces.*;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;




public class ShootLaser {

    Level level = new Level();
    Board initboard = level.getInitialBoard();

    int targetPiecesToHit = level.getTargetPiecesToHit();


    @Given("an empty initial board")
    public void anEmptyInitialBoard() {
        Board initboard;
    }

    @And("a laserPiece with orientation = {string} and with position x = {int}, y = {int}")
    public void aLaserPieceWithOrientationAndWithPositionXY(Orientation orientation, int x, int y) {
        Piece laserpiece = new LaserPiece();
        initboard.placePiece(laserpiece, x, y);
        initboard.rotatePiece(laserpiece, orientation);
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

    @When("laserPiece is fired")
    public void laserPieceIsFired() {
        Laser laser = new Laser();
    }

    @Then("a status of {string} has been raised")
    public void aStatusOfHasBeenRaised(String error) {

    }

}

