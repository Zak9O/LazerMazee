import Main.Level;
import Main.PieceWithCoordinates;
import Main.Piece;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import java.util.ArrayList;

public class Levels {
    @Given("a level where a rotatable piece must be placed at {int}, {int}")
    public void aLevelWhereARotatablePieceMustBePlacedAt(int arg0, int arg1) {
        ArrayList<PieceWithCoordinates> pieces = new ArrayList<>();
        pieces.add(new PieceWithCoordinates(new Piece(), arg0, arg1));
        Level level = new Level(pieces);
    }

    @When("level is chosen")
    public void levelIsChosen() {
    }

    @Then("give the player a board with a rotatable piece fixed at {int}, {int}")
    public void giveThePlayerABoardWithARotatablePieceFixedAt(int arg0, int arg1) {
    }

    @Given("a level where a non-rotatable piece must be placed at {int}, {int}")
    public void aLevelWhereANonRotatablePieceMustBePlacedAt(int arg0, int arg1) {
    }

    @Then("give the player a board with a non-rotatable piece fixed at {int}, {int}")
    public void giveThePlayerABoardWithANonRotatablePieceFixedAt(int arg0, int arg1) {
    }

    @Given("a level which has a piece the player can move")
    public void aLevelWhichHasAPieceThePlayerCanMove() {
    }

    @Then("give the player the piece in his inventory")
    public void giveThePlayerThePieceInHisInventory() {
    }
}
