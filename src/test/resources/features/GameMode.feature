Feature: As a player I want to be able to choose a game mode, so that the game loads that mode

  Scenario: Choosing campaign mode as a game mode
    Given the choice of "CampaginMode"
    When "CampaignMode" is selected
    Then load level from low to high level number into the game engine
    And when player fails level three times in a row stop the game

  Scenario: Choosing random level mode
    Given the choice of "RandomLevelMode"
    When the "HARD" difficulty is selected
    Then load a random level from "HARD" difficulty