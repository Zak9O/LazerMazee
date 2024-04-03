Feature: As a Player I want to be able to choose a level so that I can begin to configure a solution

  Scenario: Choosing a level
    Given the level "Level1" from the game, which has "Inventory1"
    And "Level1" has the initial board "InitialBoard1"
    And "Level1" has the solution board "SolutionBoard1"
    And "Level1" has 2 targets to hit
    When the player tries to choose "Level1"
    Then the loaded level has inventory "Inventory1"
    And the loaded level has initial board "InitialBoard1"
    And the loaded level has solution board "SolutionBoard1"
    And the loaded level has 2 targets to hit

