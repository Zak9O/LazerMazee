package Main.steps;

import Main.*;
import Main.Campaign.PredefinedCampaigns;
import SavedGames.JsonFileReader;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import java.io.IOException;
import junit.framework.Assert;

public class SaveLoadGame {
    GameEngine gameEngine;
    SaveStatusCodes response;
    GameEngine saveGameEngine;

    @Given("a game in {string} playing on level{int} of campaign{int}")
    public void aGameIn(String mode, int level, int campaign) {
        gameEngine = new GameEngine();
        gameEngine.setGameMode(GameModes.valueOf(mode));
        gameEngine.setCampaign(PredefinedCampaigns.getPredefinedCampaigns().get(campaign - 1));
        gameEngine.setLevel(gameEngine.getCampaign().getLevel(level));
        gameEngine.setConfiguration(gameEngine.getLevel().getInitialBoard());
        gameEngine.setInventory(gameEngine.getLevel().getInventory());
    }

    @When("the player tries to save the game to {string}")
    public void thePlayerTriesToSaveTheGameWithFileName(String slot) {
        response = gameEngine.saveData(slot);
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

    @Given("a game where the player is not yet playing on any mode")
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
        Assert.assertEquals(gameEngine.getLevel().hashCode(), reader.getGameData().getLevel().hashCode());
        Assert.assertEquals(gameEngine.getCampaign().hashCode(),reader.getGameData().getCampaign().hashCode());
    }

    @And("there is a game in {string} playing on level{int} of campaign{int} saved to a file with file name {string}")
    public void thePlayerHasSavedDataToAFileWithFileName(String mode, int level, int campaign, String slot) {
        saveGameEngine = new GameEngine();
        saveGameEngine.setGameMode(GameModes.valueOf(mode));
        saveGameEngine.setCampaign(PredefinedCampaigns.getPredefinedCampaigns().get(campaign - 1));
        saveGameEngine.setLevel(saveGameEngine.getCampaign().getLevel(level));
        saveGameEngine.setConfiguration(saveGameEngine.getLevel().getInitialBoard());
        saveGameEngine.setInventory(saveGameEngine.getLevel().getInventory());
        saveGameEngine.saveData(slot);
    }

    @And("the player has not saved data to a file with file name {string}")
    public void thePlayerHasNotSavedDataToAFileWithFileName(String slot) {
    }
}

