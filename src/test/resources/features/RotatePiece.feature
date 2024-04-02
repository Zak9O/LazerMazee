Feature: Player can rotate the pieces on the board so that Player can configure the board to represent the solution.

  Scenario: Non-Rotatable piece on the board attempts to be rotated, but fails

    Given a level with an empty board
    And a non-rotateble "TargetPiece" with orientation = 90
    When player tries to rotate the "TargetPiece" to orientation = 180
    Then a status of "NonRotatablePiece" has been raised

  Scenario: Rotatable piece on the board which rotates succesfully

    Given a level with an empty board
    And a rotatable "TargetPiece" placed atwith orientation = 0
    When player rotates the "TargetPiece" at orientation = 90
    Then "TargetPiece" has orientation = 90