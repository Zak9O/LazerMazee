package Main.steps;

import Main.*;
import Main.Campaign.PredefinedCampaigns;
import Main.GameModes;
import Main.Level.PredefinedLevels;
import SavedGames.JsonFileReader;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import junit.framework.Assert;
import java.io.IOException;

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
    public void theGamesDataHasBeenSavedToAFileWithFileName(String fileName)  {
        JsonFileReader reader = new JsonFileReader(fileName);

        try {
            reader.read();
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }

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
            System.err.println("Error reading file: " + e.getMessage());
        }

        Assert.assertEquals(gameEngine.getInventory(),reader.getGameData().getInventory());
        Assert.assertEquals(gameEngine.getInventory().hashCode(),reader.getGameData().getInventory().hashCode());
        Assert.assertEquals(gameEngine.getLevel(), reader.getGameData().getLevel());
        Assert.assertEquals(gameEngine.getGameMode(),reader.getGameData().getGameMode());
        Assert.assertEquals(gameEngine.getGameMode().hashCode(),reader.getGameData().getGameMode().hashCode());
        Assert.assertEquals(gameEngine.getCampaign(),reader.getGameData().getCampaign());

        int hash1 = gameEngine.getLevel().hashCode();
        int hash2 = reader.getGameData().getLevel().hashCode();

        Assert.assertEquals(gameEngine.getLevel().hashCode(), reader.getGameData().getLevel().hashCode());
        Assert.assertEquals(gameEngine.getCampaign().hashCode(),reader.getGameData().getCampaign().hashCode());
    }
}

