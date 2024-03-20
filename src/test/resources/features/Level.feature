Feature: As a Player I want to be able to choose a level so that the board has that level configuration 
  
  Scenario: Placement of rotateable piece 
    Given a level where a rotateable piece must be placed at 1, 1
    When level is chosen
    Then give the player a board with a rotateable piece fixed at 1, 1
    
  Scenario: Placement of non-rotateable piece
    Given a level where a non-rotateable piece must be placed at 1, 1
    When level is chosen
    Then give the player a board with a non-rotateable piece fixed at 1, 1

  Scenario: Give player a piece in the inventory
    Given a level which has a piece the player can move
    When level is chosen
    Then give the player the piece in his inventory