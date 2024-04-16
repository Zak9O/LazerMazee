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

    private Board configuration;
    private GameEngine gameEngine;
    private LaserStatusCode statusCode;

    @Given("an empty board configuration")
    public void anEmptyBoardConfiguration() {
        configuration = new Board();
    }

    @And("a laserPiece with orientation = {string} and with position x = {int}, y = {int}")
    public void aLaserPieceWithOrientationAndWithPositionXY(String str_orientation, int x, int y) {
        Orientation orientation = Orientation.valueOf(str_orientation);
        LaserPiece laserPiece = new LaserPiece();
        configuration.placePiece(laserPiece,orientation, x, y);
    }
    @And("a TargetAndMirror with orientation = {string}, with position x = {int}, y = {int} and AmITarget = {string}")
    public void aTargetAndMirrorWithOrientationWithPositionXYAndAmITarget(String str_orientation, int x, int y, String bool) {
        Orientation orientation = Orientation.valueOf(str_orientation);
        TargetAndMirror targetAndMirror = new TargetAndMirror(false, true, Boolean.parseBoolean(bool));
        configuration.placePiece(targetAndMirror,orientation, x, y);

    }

    @And("a GameEngine that knows the board")
    public void aGameEngineThatKnowsTheBoard() {
        gameEngine = new GameEngine();
        gameEngine.setConfiguration(configuration);

    }


    @When("laserPiece is fired")
    public void laserpieceIsFired() {
        statusCode = gameEngine.isSolutionCorrect(null);
    }


    @Then("a LaserStatus of {string} has been raised")
    public void aLaserStatusOfHasBeenRaised(String arg0) {
        Assert.assertEquals(stringToLaserStatusCode(arg0), statusCode);

    }

}
