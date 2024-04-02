Feature: As a Player I want to be able to choose a level so that I can begin to configure a solution

  Scenario: Initialisation of the Game Engines inventory
    Given a level with a levelInventory "LevelInventory"
    When the player tries to choose the level
    Then the Game Engines has inventory "LevelInventory"

  Scenario: Initialisation of the Game Engines initial board
    Given a level with an initialBoard "InitialBoardf"
    When the player tries to choose the level
    Then the Game Engines has initialBoard "InitialBoardf"

  Scenario: Initialisation of the Game Engines solution board
    Given a level with the solutionBoard "SolutionBoard"
    When the player tries to choose the level
    Then the Game Engines solutionBoard is "SolutionBoard"

  Scenario: Initialisation of the Game Engines amount of targets to hit
    Given a level with 5 pieces to hit
    When the player tries to choose the level
    Then the Game Engines pieces to hit is 5