Feature: As a Player I want to be able to shoot the laser so that I can see if I have solved the puzzle

  Scenario: Shooting the laser, the level is solved
    Given an empty initial board
    And a laserPiece with orientation = "up" and with position x = 0, y = 0
    And a "MirrorPiece" with orientation = "up" and with position x = 0, y = 1
    And a TargetPiece with orientation = "right" and with position x = 1, y = 1
    And x = 1 TargetPieces to be hit
    When laserPiece is fired
    Then a status of "LevelSolved" has been raised


  Scenario: Shooting laser, hits the wall, therefore fails
    Given an empty initial board
    And a laserPiece with orientation = "up" and with position x = 0, y = 0
    When laserPiece is fired
    Then a status of "laserHitWall" has been raised


  Scenario: Shooting laser, but it hits itself and therefore fails
    Given an empty initial board
    And a laserPiece with orientation = "up" and with position x = 0, y = 0
    And a "MirrorPiece" with orientation = "up" and with position x = 0, y = 1
    And a "MirrorPiece" with orientation = "right" and with position x = 1, y = 1
    And a "MirrorPiece" with orientation = "up" and with position x = 1, y = 0
    When laserPiece is fired
    Then a status of "laserHitsItself" has been raised

  Scenario: Shooting laser, hits invalid side of piece, therefore fails
    Given an empty initial board
    And a laserPiece with orientation = "up" and with position x = 0, y = 0
    And a "TargetPiece" with orientation = "left", with position x = 0, y = 1 and an attribute of invalid side
    When laserPiece is fired
    Then a status of "laserHitInvalidSideOfPiece" has been raised

  Scenario: Shooting laser, does hit all targets, but does not hit all tokens, therefore fails
    Given an empty initial board
    And a laserPiece with orientation = "up" and with position x = 0, y = 0
    And a "MirrorPiece" with orientation = "up" and with position x = 5, y = 5
    And a TargetPiece with orientation = "up" and with position x = 0, y = 1
    And x = 1 TargetPieces to be hit
    When laserPiece is fired
    Then a status of "LevelNotSolvedMustHitAllTargetPieces" has been raised
