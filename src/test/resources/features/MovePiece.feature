Feature: Player can move the pieces on the board so that I can configure the board to represent my solution.


  Scenario: moveable piece from inventory → ok position

    Given a level with an empty board
    And  a "MirrorPiece" in the inventory
    When player tries to place the "MirrorPiece" at board position x = 0, y = 0
    Then The board has the "MirrorPiece" at position x = 0, y = 0


  Scenario: moveable piece on board → ok board position

   Given a level with an empty board
    And a moveable "MirrorPiece" placed at board position x = 1, y = 1
    When player tries to place the "MirrorPiece" at board position x = 0, y = 0
    Then The board has the "MirrorPiece" at position x = 0, y = 0

  Scenario: non-moveable piece on board

    Given a level with an empty board
    And a non-moveable "MirrorPiece" placed at board position x = 1, y = 1
    When player tries to place the "MirrorPiece" at board position x = 0, y = 0
    Then a status of "FixedPieceException" has been raised

  Scenario: moveable piece on board → out of bounds

   Given a level with an empty board
    And a moveable "MirrorPiece" placed at board position x = 1, y = 1
    When player tries to place the "MirrorPiece" at board position x = 42, y = 42
    Then a status of "OutOfBoundsException" has been raised

  Scenario: moveable piece on board → occupied board position

    Given a level with an empty board
    And a moveable "MirrorPiece" placed at board position x = 1, y = 1
    And a moveable "TargetPiece" placed at board position x = 2, y = 2
    When player tries to place the "MirrorPiece" at board position x = 2, y = 2
    Then a response message has been returned with the statement "Occupied"
    And The board has the "MirrorPiece" at position x = 1, y = 1

  Scenario: moveable piece from inventory → occupied board position

    Given a level with an empty board
    And  a "MirrorPiece" in the inventory
    And a moveable "TargetPiece" placed at board position x = 2, y = 2
    When player tries to place the "MirrorPiece" at board position x = 2, y = 2
    Then a response message has been returned with the statement "Occupied"
    And  a "MirrorPiece" in the inventory

  Scenario: moveable piece from inventory → out of bounds

    Given a level with an empty board
    And  a "MirrorPiece" in the inventory
    When player tries to place the "MirrorPiece" at board position x = 42, y = 42
    Then a status of "OutOfBoundsException" has been raised
    And  a "MirrorPiece" in the inventory