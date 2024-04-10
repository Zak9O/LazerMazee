Feature: As a Player I want to be able to choose a level so that I can begin to configure a solution

  Scenario: Choosing a level
    Given level1 from the game
    When the player tries to choose the level
    Then the game engines level has the levels inventory
    And the game engines level has the levels initial board
    And the game engines level has the levels solution board
    And the game engines level has the same amount of target pieces as the level
