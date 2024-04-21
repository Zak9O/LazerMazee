package Main.steps;

import Main.*;
import Main.Pieces.BeamSplitter;
import Main.Verifier.*;
import Main.Pieces.LaserPiece;
import Main.Pieces.TargetAndMirror;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import junit.framework.Assert;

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

    @And("a level where {int} target must be hit")
    public void aLevelWhereTargetMustBeHit(int targetsToHit) {
        this.targetsToHit = targetsToHit;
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
}
