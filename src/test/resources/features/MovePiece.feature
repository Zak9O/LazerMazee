Feature: Player can move the pieces from the board or inventory to the board so that Player can configure the board to represent the solution.

  Scenario: movable piece from inventory → ok position
    Given a level with an empty board
    And  a "TargetAndMirror" in the inventory
    When player tries to place the "TargetAndMirror" at board position x = "0", y = "0"
    Then The board has the "TargetAndMirror" at position x = "0", y = "0"


  Scenario: movable piece on board → ok board position
    Given a level with an empty board
    And a movable "TargetAndMirror" placed at board position x = "1", y = "1"
    When player tries to place the "TargetAndMirror" at board position x = "0", y = "0"
    Then The board has the "TargetAndMirror" at position x = "0", y = "0"
    And The board does not have a piece at position x = "1", y = "1"

  Scenario: non-movable piece on board
    Given a level with an empty board
    And a non-movable "DoubleMirror" placed at board position x = "1", y = "1"
    When player tries to place the "DoubleMirror" at board position x = "0", y = "0"
    Then a status of "TriedToMoveFixedPiece" has been raised

  Scenario: movable piece on board → out of bounds
    Given a level with an empty board
    And a movable "TargetAndMirror" placed at board position x = "1", y = "1"
    When player tries to place the "TargetAndMirror" at board position x = "42", y = "42"
    Then a status of "OutOfBounds" has been raised

  Scenario: movable piece on board → occupied board position
    Given a level with an empty board
    And a movable "TargetAndMirror" placed at board position x = "1", y = "1"
    And a movable "TargetAndMirror" placed at board position x = "2", y = "2"
    When player tries to place the "TargetAndMirror" at board position x = "2", y = "2"
    Then a response message has been returned with the statement "OccupiedPosition"
    And The board has the "TargetAndMirror" at position x = "1", y = "1"

  Scenario: movable piece from inventory → occupied board position
    Given a level with an empty board
    And  a "TargetAndMirror" in the inventory
    And a movable "TargetAndMirror" placed at board position x = "2", y = "2"
    When player tries to place the "TargetAndMirror" at board position x = "2", y = "2"
    Then a response message has been returned with the statement "OccupiedPosition"
    And  a "TargetAndMirror" in the inventory

  Scenario: movable piece from inventory → out of bounds
    Given a level with an empty board
    And  a "TargetAndMirror" in the inventory
    When player tries to place the "TargetAndMirror" at board position x = "42", y = "42"
    Then a status of "OutOfBounds" has been raised
    And  a "TargetAndMirror" in the inventory

  Scenario: Non-Rotatable piece on the board attempts to be rotated, but fails
    Given a level with an empty board
    And a non-rotatable "TargetAndMirror" with orientation "DOWN" at board position x = "1", y = "1"
    When player tries to rotate the "TargetAndMirror" to orientation "UP"
    Then a status of "NonRotatablePiece" has been raised

  Scenario: Rotatable piece on the board which rotates successfully
    Given a level with an empty board
    And a rotatable "TargetAndMirror" placed at board position x = "1", y = "1" with orientation "DOWN"
    When player rotates the "TargetAndMirror" to orientation "LEFT"
    Then "TargetAndMirror" has orientation "LEFT"

  Scenario: Removing a piece from the board
    Given a level with an empty board
    And a movable "TargetAndMirror" placed at board position x = "1", y = "1"
    When player removes the piece at board position x = "1", y = "1"
    Then The board does not have a piece at position x = "1", y = "1"

  Scenario: Check if tile is occupied
    Given a level with an empty board
    And a movable "TargetAndMirror" placed at board position x = "1", y = "1"
    When player checks if the tile at board position x = 1.0, y = 1.0 is occupied
    Then a response message has been returned with the statement "OccupiedPosition"