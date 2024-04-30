  Feature: As a player I want to be able to place pieces freely on a board, so that I can construct more dynamic board configurations.


  Scenario: Place piece on empty board
    Given an empty sandbox board q
    And a PIECE_ONE that is of type "TargetAndMirror" q
    When player tries to place PIECE_ONE at board position x="0", y="0" q
    Then a status of "OK" has been raised q
    Then the board has PIECE_ONE at position x="0", y="0" q


  Scenario: Attempt to place piece outside of map
    Given an empty sandbox board q
    And a PIECE_ONE that is of type "TargetAndMirror" q
    When player tries to place PIECE_ONE at board position x="-5", y="-5" q
    Then a status of "OutOfBounds" has been raised q
    Then then PIECE_ONE has not been placed on the board q


  Scenario: Move a moveable piece on the board
    Given an empty sandbox board q
    And a PIECE_ONE that is of type "TargetAndMirror" that is placed on the board with position x="5", y="5" q
    When player tries to place PIECE_ONE at board position x="6", y="6" q
    Then a status of "OK" has been raised q
    Then the board has PIECE_ONE at position x="6", y="6" q
    Then the board does not have PIECE_ONE at position x="5", y="5" q


  Scenario: Attempt to move a non-moveable piece on the board q
    Given an empty sandbox board q
    And a non-moveable PIECE_ONE that is of type "TargetAndMirror" that is placed on the board with position x="0", y="0" q
    When player tries to place PIECE_ONE at board position x="5", y="5" q
    Then a status of "TriedToMoveFixedPiece" has been raised q
    Then the board has PIECE_ONE at position x="0", y="0" q


  Scenario: Attempt to place a piece ontop of another piece.
    Given an empty sandbox board q
    And a PIECE_ONE that is of type "TargetAndMirror" q
    And a PIECE_TWO that is a type of "CellBlocker" on position x="5", y="5" q
    When player tries to place PIECE_ONE at board position x="5", y="5" q
    Then a status of "OccupiedPosition" has been raised q
    Then then PIECE_ONE has not been placed on the board q
    Then the board has PIECE_TWO on position x="5", y="5" q


  Scenario: Rotate a piece on the board
    Given an empty sandbox board q
    And a PIECE_ONE that is of type "TargetAndMirror" that is placed on the board with position x="0", y="0" and with orientation = "0" q
    When player tries to rotate PIECE_ONE by "90" degrees q
    Then a status of "OK" has been raised q
    Then PIECE_ONE has been rotated by "90" degrees q


  Scenario: Attempt to rotate a non-rotatable piece on the board
    Given an empty sandbox board q
    And a non-rotatable PIECE_ONE that is of type "TargetAndMirror" that is placed on the board with position x="0", y="0" and with orientation = "0" q
    When player tries to rotate PIECE_ONE by "90" degrees q
    Then a status of "NonRotatablePiece" has been raised q
    Then PIECE_ONE has still has a orientation of "0" q


  Scenario: Attempt to rotate a piece that is not on the board.
    Given an empty sandbox board q
    And a PIECE_ONE that is of type "TargetAndMirror" q
    When player tries to rotate PIECE_ONE by "90" degrees q
    Then a status of "PieceNotOnBoard" has been raised q
    Then PIECE_ONE has no orientation q

  Scenario: Attempt to place a piece in occupied area.
    Given an empty sandbox board q
    And a PIECE_ONE that is of type "TargetAndMirror" q
    And a PIECE_TWO that is a type of "DoubleMirror" on position x="5", y="5" q
    When player tries to place PIECE_ONE at board position x="4", y="4" q
    Then a status of "OccupiedPosition" has been raised q
    Then then PIECE_ONE has not been placed on the board q
    Then the board has PIECE_TWO on position x="5", y="5" q

  Scenario: Attempt to place right beside other piece.
    Given an empty sandbox board q
    Given standard test settings q
    And a PIECE_ONE that is of type "TargetAndMirror" q
    And a PIECE_TWO that is a type of "DoubleMirror" on position x="5", y="5" q
    When player tries to place PIECE_ONE at board position x="77", y="77" q
    Then a status of "OK" has been raised q
    Then the board has PIECE_TWO on position x="5", y="5" q

  Scenario: Remove piece from predefined Level
    Given predefined level 1
    When player tries to remove the peice at position x=200.0, y=400.0
    Then there is no piece at position x=200.0, y=400.0




