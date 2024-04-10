import Main.*;
import Main.Pieces.DoubleMirror;
import Main.Pieces.LaserPiece;
import Main.Pieces.Piece;
import Main.Pieces.TargetAndMirror;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import junit.framework.Assert;

import static Main.LaserStatusCodeFactory.stringToLaserStatusCode;

public class ShootLaser {

    Board configuration;
    GameEngine gameEngine;

    @Given("an empty board configuration")
    public void anEmptyBoardConfiguration() {
        configuration = new Board();

    }

    @And("a laserPiece with orientation = {string} and with position x = {int}, y = {int}")
    public void aLaserPieceWithOrientationAndWithPositionXY(String str_orientation, int x, int y) {

        Orientation orientation = OrientationFactory.stringToOrientation(str_orientation);
        LaserPiece laserPiece = new LaserPiece();
        configuration.placePiece(laserPiece,orientation, x, y);
    }

    @And("a TargetAndMirror with orientation = {string}, with position x = {int}, y = {int} and AmITarget = {string}")
    public void aTargetAndMirrorWithOrientationWithPositionXYAndAmITarget(String str_orientation, int x, int y, String bool) {

        Orientation orientation = OrientationFactory.stringToOrientation(str_orientation);
        TargetAndMirror targetAndMirror = new TargetAndMirror(false, true, Boolean.valueOf(bool));
        configuration.placePiece(targetAndMirror,orientation, x, y);
    }

    @When("laserPiece is fired")
    public void laserpieceIsFired() {
        gameEngine = new GameEngine();
        gameEngine.isSolutionCorrect(configuration, null);
    }


    @Then("a LaserStatus of {string} has been raised")
    public void aLaserStatusOfHasBeenRaised(String arg0) {
        gameEngine = new GameEngine();
        Assert.assertEquals(stringToLaserStatusCode(arg0), gameEngine.isSolutionCorrect(configuration,null));

    }
}
