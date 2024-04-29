Feature: As a Player I want to be able to shoot the laser so that I can see if I have solved the puzzle

  Scenario: Level is solved
    Given an empty board configuration
    And a laserPiece with orientation = "UP" and with position x = "0", y = "0"
    And a TargetAndMirror with orientation = "UP", with position x = "0", y = "1" and AmITarget = "true"
    And a level where 1 targets must be hit
    When laserPiece is fired
    Then a LaserStatus of "Ok" has been raised

  Scenario: Laser out of bounds
    Given an empty board configuration
    And a laserPiece with orientation = "UP" and with position x = "0", y = "0"
    When laserPiece is fired
    Then a LaserStatus of "LaserOutOfBounds" has been raised

  Scenario: Laser crashes into piece
    Given an empty board configuration
    And a laserPiece with orientation = "UP" and with position x = "0", y = "0"
    And a TargetAndMirror with orientation = "LEFT", with position x = "0", y = "1" and AmITarget = "false"
    When laserPiece is fired
    Then a LaserStatus of "LaserCrashedIntoPiece" has been raised

  Scenario: Not all tokens was hit
    Given an empty board configuration
    And a laserPiece with orientation = "UP" and with position x = "0", y = "0"
    And a TargetAndMirror with orientation = "LEFT", with position x = "4", y = "4" and AmITarget = "false"
    And a TargetAndMirror with orientation = "UP", with position x = "0", y = "1" and AmITarget = "false"
    When laserPiece is fired
    Then a LaserStatus of "NotAllTokensHit" has been raised


  Scenario: Not all tokens were hit
    Given an empty board configuration
    And a laserPiece with orientation = "UP" and with position x = "0", y = "0"
    And a TargetAndMirror with orientation = "RIGHT", with position x = "0", y = "1" and AmITarget = "false"
    And a TargetAndMirror with orientation = "RIGHT", with position x = "1", y = "1" and AmITarget = "false"
    When laserPiece is fired
    Then a LaserStatus of "NotAllTargetsHit" has been raised

  Scenario: Not all tokens are hit when two pieces are equal
    Given an empty board configuration
    And a laserPiece with orientation = "RIGHT" and with position x = "0", y = "0"
    And a TargetAndMirror with orientation = "RIGHT", with position x = "0", y = "1" and AmITarget = "false"
    And a TargetAndMirror with orientation = "LEFT", with position x = "4", y = "0" and AmITarget = "false"
    And a TargetAndMirror with orientation = "UP", with position x = "4", y = "4" and AmITarget = "false"
    When laserPiece is fired
    Then a LaserStatus of "NotAllTokensHit" has been raised

  Scenario: Level solved with beam splitter
    Given an empty board configuration
    And a "LaserPiece" with orientation = "RIGHT" and with position x = "0", y = "2"
    And a "BeamSplitter" with orientation = "DOWN" and with position x = "2", y = "2"
    And a TargetAndMirror with orientation = "RIGHT", with position x = "4", y = "2" and AmITarget = "true"
    And a TargetAndMirror with orientation = "DOWN", with position x = "2", y = "0" and AmITarget = "true"
    And a level where 2 targets must be hit
    When laserPiece is fired
    Then a LaserStatus of "Ok" has been raised

  Scenario: Level solved with checkpoint
    Given an empty board configuration
    And a "LaserPiece" with orientation = "DOWN" and with position x = "1", y = "4"
    And a "Checkpoint" with orientation = "DOWN" and with position x = "0", y = "3"
    And a TargetAndMirror with orientation = "LEFT", with position x = "1", y = "0" and AmITarget = "false"
    And a TargetAndMirror with orientation = "UP", with position x = "0", y = "0" and AmITarget = "false"
    And a TargetAndMirror with orientation = "UP", with position x = "0", y = "4" and AmITarget = "false"
    And a level where 1 targets must be hit
    When laserPiece is fired
    Then a LaserStatus of "Ok" has been raised

  Scenario: Designated target not hit
    Given an empty board configuration
    And a "LaserPiece" with orientation = "DOWN" and with position x = "1", y = "4"
    And a "Checkpoint" with orientation = "DOWN" and with position x = "0", y = "3"
    And a TargetAndMirror with orientation = "LEFT", with position x = "1", y = "0" and AmITarget = "true"
    And a TargetAndMirror with orientation = "UP", with position x = "0", y = "0" and AmITarget = "false"
    And a TargetAndMirror with orientation = "UP", with position x = "0", y = "4" and AmITarget = "false"
    And a level where 1 targets must be hit
    When laserPiece is fired
    Then a LaserStatus of "DesignatedTargetNotHit" has been raised

  Scenario: Laser passes cell blocker
    Given an empty board configuration
    And a "LaserPiece" with orientation = "UP" and with position x = "0", y = "0"
    And a "CellBlocker" with orientation = "UP" and with position x = "0", y = "1"
    And a TargetAndMirror with orientation = "UP", with position x = "0", y = "2" and AmITarget = "true"
    And a level where 1 targets must be hit
    When laserPiece is fired
    Then a LaserStatus of "Ok" has been raised

  Scenario: Laser hits laser piece
    Given an empty board configuration
    And a "LaserPiece" with orientation = "LEFT" and with position x = "4", y = "2"
    And a TargetAndMirror with orientation = "RIGHT", with position x = "3", y = "2" and AmITarget = "false"
    And a TargetAndMirror with orientation = "UP", with position x = "3", y = "1" and AmITarget = "false"
    And a TargetAndMirror with orientation = "LEFT", with position x = "4", y = "1" and AmITarget = "false"
    And a level where 0 targets must be hit
    When laserPiece is fired
    Then a LaserStatus of "LaserCrashedIntoPiece" has been raised
      