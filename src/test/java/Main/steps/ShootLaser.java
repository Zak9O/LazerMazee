package Main.steps;

import Main.*;
import Main.Orientations.Orientation;
import Main.Orientations.OrientationFactory;
import Main.Pieces.Piece;
import Main.Pieces.PieceFactory;
import Main.Verifier.*;
import Main.Pieces.LaserPiece;
import Main.Pieces.TargetAndMirror;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import io.cucumber.java.eo.Do;
import junit.framework.Assert;
import org.springframework.cglib.core.MethodWrapper;

import static Main.Verifier.VerificationStatusCodeFactory.stringToLaserStatusCode;
import static java.lang.Double.parseDouble;

public class ShootLaser {

    private Board configuration;
    private VerificationResult result;
    private int targetsToHit;

    @Given("an empty board configuration")
    public void anEmptyBoardConfiguration() {
        configuration = new Board();
    }

    @And("a laserPiece with orientation = {string} and with position x = {string}, y = {string}")
    public void aLaserPieceWithOrientationAndWithPositionXY(String orientation, String x, String y) {
        Orientation orientationExp = OrientationFactory.enumStringToOrientation(orientation);
        LaserPiece laserPiece = new LaserPiece();
        configuration.placePiece(laserPiece, orientationExp, parseDouble(x), parseDouble(y));
    }

    @And("a TargetAndMirror with orientation = {string}, with position x = {string}, y = {string} and AmITarget = {string}")
    public void aTargetAndMirrorWithOrientationWithPositionXYAndAmITarget(String orientation, String x, String y, String bool) {
        Orientation orientationPiece = OrientationFactory.enumStringToOrientation(orientation);
        TargetAndMirror targetAndMirror = new TargetAndMirror(false, true, Boolean.parseBoolean(bool));
        configuration.placePiece(targetAndMirror, orientationPiece, parseDouble(x), parseDouble(y));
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

    @And("a {string} with orientation = {string} and with position x = {string}, y = {string}")
    public void aWithOrientationAndWithPositionXY(String pieceStr, String orientation, String x, String y) {
        Piece piece = PieceFactory.StringToPiece(pieceStr, false, true, false);
        Orientation orientationExp = OrientationFactory.enumStringToOrientation(orientation);
        configuration.placePiece(piece, orientationExp, parseDouble(x), parseDouble(y));
    }

    @And("a level where {int} targets must be hit")
    public void aLevelWhereTargetsMustBeHit(int targetsToHit) {
        this.targetsToHit = targetsToHit;
    }
}
