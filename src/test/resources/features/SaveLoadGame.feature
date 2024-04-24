Feature: As a Player I want to be able to save my current data so that I can close the game and reload it later

  Scenario: Saving data
    Given a game with game data
    When the player tries to save the game with file name "FirstSave"
    Then the games data has been saved to a file with file name "FirstSave"
    And a status of "GameDataSaved" is raised

  Scenario: Reloading data
    Given a game where the game mode is not chosen
    When the player tries to load data from a file with name "FirstSave"
    Then the game has the game data from "FirstSave"
    And a status of "GameDataLoaded" is raised