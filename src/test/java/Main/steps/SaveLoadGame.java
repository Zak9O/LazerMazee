package Main.steps;

import Main.*;
import Main.Campaign.PredefinedCampaigns;
import Main.Level.PredefinedLevels;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;

import java.io.IOException;
import java.util.Objects;

public class SaveLoadGame {
    GameEngine gameEngine;
    SaveStatusCodes response;

    @Given("a game with game data")
    public void aGameIn() {
        gameEngine = new GameEngine();
        gameEngine.setGameMode(GameModes.CampaignMode);
        gameEngine.setLevel(PredefinedLevels.getPredefinedLevels().get(5));
        gameEngine.setCampaign(PredefinedCampaigns.getPredefinedCampaigns().get(2));
        gameEngine.setConfiguration(PredefinedLevels.getPredefinedLevels().get(0).getInitialBoard());
        gameEngine.setInventory(PredefinedLevels.getPredefinedLevels().get(0).getInventory());
    }

    @When("the player tries to save the game with file name {string}")
    public void thePlayerTriesToSaveTheGameWithFileName(String fileName) {
        response = gameEngine.saveData(fileName);
    }

    @Then("the games data has been saved to a file with file name {string}")
    public void theGamesDataHasBeenSavedToAFileWithFileName(String fileName) throws IOException {
        JsonFileReader reader = new JsonFileReader(fileName);
        JsonFileWriter writer = new JsonFileWriter("test");

        try {
            reader.read();
        } catch (IOException e) {
            e.printStackTrace();
        }

        writer.setGameData(reader.getGameData());
        writer.write();
        Assert.assertEquals(gameEngine.getLevel(), reader.getGameData().getLevel());
        Assert.assertEquals(gameEngine.getInventory(),reader.getGameData().getInventory());
        Assert.assertEquals(gameEngine.getGameMode(),reader.getGameData().getGameMode());
        Assert.assertEquals(gameEngine.getCampaign(),reader.getGameData().getCampaign());

    }

    @And("a status of {string} is raised")
    public void aStatusOfIsRaised(String statusCode) {
        Assert.assertEquals(response, SaveStatusCodes.valueOf(statusCode));
    }

    @Given("a game where the game mode is not chosen")
    public void aGameWhereTheGameModeIsNotChosen() {
        gameEngine = new GameEngine();
    }


    @When("the player tries to load data from a file with name {string}")
    public void thePlayerTriesToLoadDataFromAFileWithName(String save) {
        response = gameEngine.loadData(save);
    }


    @Then("the game has the game data from {string}")
    public void theGameHasTheGameDataFrom(String save) {
        JsonFileReader reader = new JsonFileReader(save);

        try {
            reader.read();
        } catch (IOException e) {
            e.printStackTrace();
        }

        Assert.assertEquals(gameEngine.getLevel(), reader.getGameData().getLevel());
        Assert.assertEquals(gameEngine.getInventory(),reader.getGameData().getInventory());
        Assert.assertEquals(gameEngine.getGameMode(),reader.getGameData().getGameMode());
        Assert.assertEquals(gameEngine.getCampaign(),reader.getGameData().getCampaign());
    }
}

