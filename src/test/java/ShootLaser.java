import Main.Board;
import Main.Orientation;
import Main.OrientationFactory;
import Main.Pieces.LaserPiece;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;

public class ShootLaser {

    Board configuration;

    @Given("an empty board configuration")
    public void anEmptyBoardConfiguration() {
        configuration = new Board();

    }

    @And("a laserPiece with orientation = {string} and with position x = {int}, y = {int}")
    public void aLaserPieceWithOrientationAndWithPositionXY(String str_orientation, int arg1, int arg2) {

        Orientation orientation = OrientationFactory.stringToOrientation(str_orientation);
        LaserPiece laserPiece = new LaserPiece();






    }

    @And("a DoubleMirror with orientation = {string} and with position x = {int}, y = {int}")
    public void aDoubleMirrorWithOrientationAndWithPositionXY(String arg0, int arg1, int arg2) {
    }

    @And("a TargetAndMirror with orientation = {string}, with position x = {int}, y = {int} and AmITarget = {string}")
    public void aTargetAndMirrorWithOrientationWithPositionXYAndAmITarget(String arg0, int arg1, int arg2, String arg3) {
    }

    @When("laserPiece is fired")
    public void laserpieceIsFired() {
    }

    @And("a TargetAndMirror with orientation = {string}, with position x = {int}, y = {int}")
    public void aTargetAndMirrorWithOrientationWithPositionXY(String arg0, int arg1, int arg2) {
    }

    @Given("an empty initial board")
    public void anEmptyInitialBoard() {
    }

    @And("a {string} with orientation = {string} and with position x = {int}, y = {int}")
    public void aWithOrientationAndWithPositionXY(String arg0, String arg1, int arg2, int arg3) {
    }
}
