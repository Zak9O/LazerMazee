package Main.steps;





import Main.Boards.SandboxBoard;
import Main.Orientations.Orientation;
import Main.Pieces.Piece;
import Main.Pieces.PieceFactory;
import Main.Pieces.TargetAndMirror;
import Main.Point;
import Main.Verifier.*;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.List;

import static Main.Settings.getSettings;
import static Main.Verifier.VerificationStatusCodeFactory.stringToLaserStatusCode;
import static java.lang.Double.parseDouble;
import static org.junit.jupiter.api.Assertions.*;

public class ShootLaserSandbox {

        SandboxBoard configuration;
        BoardVerifier verifier;

        Piece PIECE_ONE;
        Piece PIECE_TWO;

        VerificationResult result;


    @Given("an empty sandbox board s")
    public void anEmptySandboxBoardS() {
        configuration = new SandboxBoard();

    }

    @Given("standard test settings s")
    public void standardTestSettingsS() {
        getSettings().testSettings();
    }

    @Given("a PIECE_ONE that is of type {string} that is placed on the board with position x={string}, y={string} and with orientation = {string} s")
    public void aPIECE_ONEThatIsOfTypeThatIsPlacedOnTheBoardWithPositionXYAndWithOrientationS(String pieceType, String x, String y, String orientation) {
        PIECE_ONE = PieceFactory.stringToPiece(pieceType);
        Point coordinate = new Point(parseDouble(x),parseDouble(y));
        configuration.placePiece(PIECE_ONE, new Orientation(parseDouble(orientation)) ,coordinate);
    }


    @When("the configuration is verified for {int} target s")
    public void theConfigurationIsVerifiedForTarget(int targetsToHit) {
        verifier = new BoardVerifier(configuration,targetsToHit);
        result = verifier.verifyConfiguration();
    }


    @Then("a status of {string} is raised s")
    public void aStatusOfIsRaised(String status) {





        assertEquals(stringToLaserStatusCode(status),result.statusCode);
    }

    @Then("the laser has increasing y coordinate s")
    public void theLaserHasIncreasingYCoordinate() {

        double y1 = result.laser.getFragments()[0].getTrace().get(1);
        double y2 = result.laser.getFragments()[0].getTrace().get(3);
        assertTrue(y1 < y2);

    }

    @Given("a PIECE_TWO that is of type {string} that is placed on the board with position x={string}, y={string} and with orientation = {string} s")
    public void aPIECE_TWOThatIsOfTypeThatIsPlacedOnTheBoardWithPositionXYAndWithOrientationS(String pieceType, String x, String y, String orientation) {
        PIECE_TWO = PieceFactory.stringToPiece(pieceType);
        Point coordinate = new Point(parseDouble(x),parseDouble(y));
        configuration.placePiece(PIECE_TWO, new Orientation(parseDouble(orientation)) ,coordinate);
    }


    @Given("a PIECE_TWO that is a target placed on the board with position x={string}, y={string} and with orientation = {string} s")
    public void aPIECE_TWOThatIsATargetPlacedOnTheBoardWithPositionXYAndWithOrientationS(String x, String y, String orientation) {
        PIECE_TWO = new TargetAndMirror(false,false,true);
        Point coordinate = new Point(parseDouble(x),parseDouble(y));
        configuration.placePiece(PIECE_TWO, new Orientation(parseDouble(orientation)) ,coordinate);
    }


    @Then("the laser will be split into two lasers that end in the points x={string}, y={string} and x={string}, y={string} s")
    public void theLaserWillBeSplitIntoTwoLasersThatEndInThePointsXYAndXY(String x1, String y1, String x2, String y2) {

        List<Double> traceLaser1= result.laser.getFragments()[0].getTrace();
        List<Double> traceLaser2= result.laser.getFragments()[1].getTrace();

        double y1Res = traceLaser1.get(traceLaser1.size()-1);
        double x1Res = traceLaser1.get(traceLaser1.size()-2);
        double y2Res = traceLaser2.get(traceLaser2.size()-1);
        double x2Res = traceLaser2.get(traceLaser2.size()-2);

        assertTrue( (Math.abs(x1Res-parseDouble(x1)))<getSettings().TOLERENCE);
        assertTrue( (Math.abs(y1Res-parseDouble(y1)))<getSettings().TOLERENCE);
        assertTrue( (Math.abs(x2Res-parseDouble(x2)))<getSettings().TOLERENCE);
        assertTrue( (Math.abs(y2Res-parseDouble(y2)))<getSettings().TOLERENCE);
    }

    //TODO SUS
    @Then("the x coordinate will decrease after the flicker is hit s")
    public void theXCoordinateWillDecreaseAfterTheFlickerIsHit() {

        List<Double> traceLaser1= result.laser.getFragments()[0].getTrace();

        double xEnd = traceLaser1.get(traceLaser1.size()-2);
        double xStart = traceLaser1.get(1);

        assertTrue(xStart > xEnd);

    }



}

