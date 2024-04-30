Feature: As a Player I want to be able to save my current data so that I can close the game and reload it later

  Scenario: Saving data
    Given a game in "CampaignMode" playing on level1 of campaign1
    When the player tries to save the game to "Slot1"
    Then the games data has been saved to a file with file name "Slot1"
    And a status of "GameDataSaved" is raised

  Scenario: Reloading data when there is data is the chosen slot
    Given a game where the player is not yet playing on any mode
    And there is a game in "CampaignMode" playing on level1 of campaign1 saved to a file with file name "Slot1"
    When the player tries to load data from a file with name "Slot1"
    Then the game has the game data from "Slot1"
    And a status of "GameDataLoaded" is raised

  Scenario: Reloading data when there is not data is the chosen slot
    Given a game where the player is not yet playing on any mode
    And the player has not saved data to a file with file name "Slot5"
    When the player tries to load data from a file with name "Slot5"
    Then a status of "GameDataLoadError" is raised