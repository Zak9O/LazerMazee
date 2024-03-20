Feature: As a Player I can adjust the pieces on the board so that I can configure the board to represent my solution.

  Scenario: adjustable piece from inventory to non-occupied tile
    Given a level with an empty board
    And a "MirrorPiece" in the inventory
    When player tries to place the "MirrorPiece" at board position x = 0, y = 0, Ori = "up"
    Then The board has the "MirrorPiece" at position x = 0, y = 0, Ori = "up"

  Scenario: Adjustable piece from inventory to occupied tile
    Given a level with an empty board
    And  a "MirrorPiece" in the inventory
    And a "TargetPiece" placed at board position x = 2, y = 2, Ori = "up"
    When player tries to place the "MirrorPiece" at board position x = 2, y = 2, Ori = "down"
    Then a response message has been returned with the statement "Occupied"
    And  a "MirrorPiece" in the inventory

  Scenario: Adjustable piece from inventory to out-of-bounds
    Given a level with an empty board
    And  a "MirrorPiece" in the inventory
    When player tries to place the "MirrorPiece" at board position x = 42, y = 42, Ori = "down"
    Then a status of "OutOfBoundsException" has been raised
    And  a "MirrorPiece" in the inventory

  Scenario: moveable piece on board sucessful move
    Given a level with an empty board
    And a moveable "MirrorPiece" placed at board position x = 1, y = 1, Ori = "up"
    When player tries to place the "MirrorPiece" at board position x = 0, y = 0, Ori = "up"
    Then The board has the "MirrorPiece" at position x = 0, y = 0, Ori = "up"

  Scenario: non-moveable piece on board fixed piece
    Given a level with an empty board
    And a non-moveable "MirrorPiece" placed at board position x = 1, y = 1, Ori = "up"
    When player tries to place the "MirrorPiece" at board position x = 0, y = 0, Ori = "up"
    Then a status of "FixedPieceException" has been raised

  Scenario: moveable piece on board to out-of-bounds
    Given a level with an empty board
    And a moveable "MirrorPiece" placed at board position x = 1, y = 1, Ori = "up"
    When player tries to place the "MirrorPiece" at board position x = 42, y = 42, Ori = "up"
    Then a status of "OutOfBoundsException" has been raised

  Scenario: moveable piece on board with occupied board postion
    Given a level with an empty board
    And a moveable "MirrorPiece" placed at board position x = 1, y = 1, Ori = "up"
    And a moveable "TargetPiece" placed at board position x = 2, y = 2, Ori = "up"
    When player tries to place the "MirrorPiece" at board position x = 2, y = 2, Ori "up"
    Then a response message has been returned with the statement "Occupied"
    And The board has the "MirrorPiece" at position x = 1, y = 1, Ori = "up"


  Scenario: Non-Rotatable piece on the board attempts to be rotated, but fails
    Given a level with an empty board
    And a moveable "MirrorPiece" placed at board position x = 1, y = 1, Ori = "up"
    When player tries to rotate the "MirrorPiece" at board position x = 1, y = 1, Ori = "down"
    Then a response message has been returned with the statement "Non-rotatable"
    And The board has the "MirrorPiece" at position x = 1, y = 1, Ori = "up"


  Scenario: Rotatable piece on the board which rotates
    Given a level with an empty board
    And a moveable "MirrorPiece" placed at board position x = 1, y = 1, Ori = "up"
    When player tries to rotate the "MirrorPiece" at board position x = 1, y = 1 , Ori = "up"
    Then The board has the "MirrorPiece" at position x = 1, y = 1, Ori = "up"

