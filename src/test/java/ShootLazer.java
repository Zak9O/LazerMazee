
import Main.Board;
import Main.Level;
import Main.MoveStatusCode;
import Main.Pieces.Piece;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

import java.util.HashMap;
import java.util.Map;

public class ShootLazer {

    @Given("a level with an empty board")
    public void aLevelWithAnEmptyBoard() {

    }
    @And("a LazerPiece with orientation = {string} and with position x = {int}, y = {int}")
    public void aLazerPieceWithOrientationAndWithPositionXY(String arg0, int arg1, int arg2) {


    }

    @And("a {string} with orientation = {string} and with position x = {int}, y = {int}")
    public void aWithOrientationAndWithPositionXY(String arg0, String arg1, int arg2, int arg3) {

    }

    @And("a TargetPiece with orientation = {string} and with position x = {int}, y = {int}")
    public void aTargetPieceWithOrientationAndWithPositionXY(String arg0, int arg1, int arg2) {

    }

    @And("x = {int} TargetPieces to be hit")
    public void xTargetPiecesToBeHit(int arg0) {

    }

    @When("LazerPiece is fired")
    public void lazerpieceIsFired() {
    }

    @Then("a status of {string} has been raised")
    public void aStatusOfHasBeenRaised(String error) {
        MoveStatusCode expectedResponse = MoveStatusCode.valueOf(error);
        Assert.assertEquals(expectedResponse, );
    }
}

