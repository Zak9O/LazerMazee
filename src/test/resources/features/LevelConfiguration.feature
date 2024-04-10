Feature: As a Player I want to be able to choose a level so that I can begin to configure a solution

  Scenario: Choosing a level
    Given level1 from the game
    When the player tries to choose level1
    Then the game engines level has level1s inventory
    And the game engines level has level1s initial board
    And the game engines level has level1s solution board
    And the game engines level has the same amount of target pieces as level1

