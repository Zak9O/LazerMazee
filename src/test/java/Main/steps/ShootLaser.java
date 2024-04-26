package Main.steps;

import Main.*;
import Main.Pieces.Piece;
import Main.Pieces.PieceFactory;
import Main.Verifier.*;
import Main.Pieces.LaserPiece;
import Main.Pieces.TargetAndMirror;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import junit.framework.Assert;
import org.springframework.cglib.core.MethodWrapper;

import static Main.Verifier.VerificationStatusCodeFactory.stringToLaserStatusCode;

public class ShootLaser {

    private Board configuration;
    private VerificationResult result;
    private int targetsToHit;

    @Given("an empty board configuration")
    public void anEmptyBoardConfiguration() {
        configuration = new Board();
    }

    @And("a laserPiece with orientation = {string} and with position x = {int}, y = {int}")
    public void aLaserPieceWithOrientationAndWithPositionXY(String str_orientation, int x, int y) {
        Orientation orientation = Orientation.valueOf(str_orientation);
        LaserPiece laserPiece = new LaserPiece();
        configuration.placePiece(laserPiece, orientation, x, y);
    }

    @And("a TargetAndMirror with orientation = {string}, with position x = {int}, y = {int} and AmITarget = {string}")
    public void aTargetAndMirrorWithOrientationWithPositionXYAndAmITarget(String str_orientation, int x, int y, String bool) {
        Orientation orientation = Orientation.valueOf(str_orientation);
        TargetAndMirror targetAndMirror = new TargetAndMirror(false, true, Boolean.parseBoolean(bool));
        configuration.placePiece(targetAndMirror, orientation, x, y);
    }

    @When("laserPiece is fired")
    public void laserpieceIsFired() {
        BoardVerifier boardVerifier = new BoardVerifier(configuration, targetsToHit);
        result = boardVerifier.verifyConfiguration();
    }

    @Then("a LaserStatus of {string} has been raised")
    public void aLaserStatusOfHasBeenRaised(String arg0) {
        Assert.assertEquals(stringToLaserStatusCode(arg0), result.statusCode);
    }

    @And("a {string} with orientation = {string} and with position x = {int}, y = {int}")
    public void aWithOrientationAndWithPositionXY(String pieceStr, String orientationStr, int x, int y) {
        Piece piece = PieceFactory.StringToPiece(pieceStr, false, true, false);
        Orientation orientation = Orientation.valueOf(orientationStr);
        configuration.placePiece(piece, orientation, x, y);
    }

    @And("a level where {int} targets must be hit")
    public void aLevelWhereTargetsMustBeHit(int targetsToHit) {
        this.targetsToHit = targetsToHit;
    }
}
