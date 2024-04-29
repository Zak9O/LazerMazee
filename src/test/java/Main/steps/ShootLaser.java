package Main.steps;


import Main.Boards.Board;
import Main.Boards.StandardBoard;
import Main.Orientations.Orientation;
import Main.*;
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

import junit.framework.Assert;

import static Main.Verifier.VerificationStatusCodeFactory.stringToLaserStatusCode;
import static java.lang.Double.parseDouble;

public class ShootLaser {

    private Board configuration;
    private VerificationResult result;
    private int targetsToHit;

    @Given("an empty board configuration")
    public void anEmptyBoardConfiguration() {
        configuration = new StandardBoard();
    }

    @And("a laserPiece with orientation = {string} and with position x = {string}, y = {string}")
    public void aLaserPieceWithOrientationAndWithPositionXY(String str_orientation, String x, String y) {
        Orientation orientation = OrientationFactory.enumStringToOrientation(str_orientation);
        LaserPiece laserPiece = new LaserPiece();
        configuration.placePiece(laserPiece, orientation, Double.parseDouble(x), Double.parseDouble(y));
    }

    @And("a TargetAndMirror with orientation = {string}, with position x = {string}, y = {string} and AmITarget = {string}")
    public void aTargetAndMirrorWithOrientationWithPositionXYAndAmITarget(String str_orientation, String x, String y, String bool) {
        Orientation orientation = OrientationFactory.enumStringToOrientation(str_orientation);
        TargetAndMirror targetAndMirror = new TargetAndMirror(false, true, Boolean.parseBoolean(bool));
        configuration.placePiece(targetAndMirror, orientation, Double.parseDouble(x), Double.parseDouble(y));
    }

    @When("laserPiece is fired")
    public void laserpieceIsFired() {
        BoardVerifier boardVerifier = new BoardVerifier(configuration, targetsToHit);
        result = boardVerifier.verifyConfiguration();
    }

    @Then("a LaserStatus of {string} has been raised")
    public void aLaserStatusOfHasBeenRaised(String arg0) {

        VerificationStatusCode result1 = result.statusCode;

        Assert.assertEquals(VerificationStatusCode.valueOf(arg0), result.statusCode);
    }

    @And("a {string} with orientation = {string} and with position x = {string}, y = {string}")
    public void aWithOrientationAndWithPositionXY(String pieceStr, String orientationStr, String x, String y) {
        Piece piece = PieceFactory.stringToPiece(pieceStr, false, true, false);
        Orientation orientation = OrientationFactory.enumStringToOrientation(orientationStr);
        configuration.placePiece(piece, orientation, Double.parseDouble(x), Double.parseDouble(y));
    }

    @And("a level where {int} targets must be hit")
    public void aLevelWhereTargetsMustBeHit(int targetsToHit) {
        this.targetsToHit = targetsToHit;
    }
}
