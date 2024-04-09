Feature: As a Player I want to be able to shoot the laser so that I can see if I have solved the puzzle

  Scenario: Laser moves and hits wall
    Given an empty board configuration
    And a LaserPiece with orientation = "up" and  position x = 0, y = 2
    When laser is fired
    Then the laser will have a lasertracker consisting of the points (0,3) and (0,4).

  Scenario: Laser is reflected and hits piece
    Given an empty board configuration
    And a LaserPiece with orientation = "up" and  position x = 2, y = 0
    And a "TargetAndMirror" with orientation = "right" and  position x = 2, y = 1
    When LaserPiece is fired
    Then the laser will have a lasertracker consisting of the points (3,1) and (4,1).


  Scenario: Laser is split by BeamSplitter and hits walls
    Given an empty board configuration
    And a LaserPiece with orientation = "up" and  position x = 2, y = 0
    And a "BeamSplitter" with orientation = "right" and  position x = 2, y = 1
    When LaserPiece is fired
    Then the laser will have a lasertracker consisting of the points (2,2), (2,3) and (2,4).
    And  a different laser will have a lasertracker consisting of the points (3,1) and (4,1)

  Scenario: Shooting laser, hits invalid side of piece, therefore fails
    Given an empty initial board
    And a LaserPiece with orientation = "up" and with position x = 0, y = 0
    And a "TargetAndMirror" with orientation = "left", with position x = 0, y = 1 and an attribute of invalid side
    When LaserPiece is fired
    Then a status of "laserHitInvalidSideOfPiece" has been raised

  Scenario: Shooting laser, does hit all targets, but does not hit all tokens, therefore fails
    Given an empty initial board
    And a LaserPiece with orientation = "up" and with position x = 0, y = 0
    And a "TargetAndMirror" with orientation = "up" and with position x = 5, y = 5
    And a TargetAndMirror with orientation = "up" and with position x = 0, y = 1
    And x = 1 TargetAndMirrors to be hit
    When LaserPiece is fired
    Then a status of "LevelNotSolvedMustHitAllTargetAndMirrors" has been raised
