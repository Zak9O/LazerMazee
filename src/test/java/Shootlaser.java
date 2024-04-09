import Main.Board;
import Main.Level;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;

import java.util.ArrayList;

public class Shootlaser {


    @Given("an empty board configuration")
    public void anEmptyBoardConfiguration() {
        Board configuration = new Board();

    }
    @And("a LaserPiece with orientation = {string} and  position x = {int}, y = {int}")
    public void aLaserPieceWithOrientationAndPositionXY(String arg0, int arg1, int arg2) {


    }
}
