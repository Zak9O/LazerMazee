Feature: As a Player I want to choose a level so that I can play the game



  Scenario: Placement of rotatable piece
    Given a level where a rotateble “MirrorPiece” must be placed at 1, 1
    And the "MirrorPiece" has orientation "Up"
    When the player choses the level
    Then the player has been given a board with a rotateable “MirrorPiece” fixed at 1, 1 with orientation "up"  Scenario: Placement of rotatable piece
    Given a level where a rotateble “MirrorPiece” must be placed at 1, 1
    And the "MirrorPiece" has orientation "Up"
    When the player choses the level
    Then the player has been given a board with a rotateable “MirrorPiece” fixed at 1, 1 with orientation "up"  Scenario: Placement of rotatable piece
    Given a level where a rotateble “MirrorPiece” must be placed at 1, 1
    And the "MirrorPiece" has orientation "Up"
    When the player choses the level
    Then the player has been given a board with a rotateable “MirrorPiece” fixed at 1, 1 with orientation "up"

  Scenario: Placement of non-rotatable piece
    Given a level where a non-rotatable “TargetPiece” must be placed at 1, 1
    And the "TargetPiece" has orientation "Down"
    When the player choses the level
    Then the player has been given a board with a non-rotateable “TargetPiece” fixed at 1, 1 with orientation "Down"

  Scenario: Give player piece in inventory
    Given a level which has a “MirrorPiece” the player can move
    When level is chosen
    Then the player has been given the “MirrorPiece” in their inventory