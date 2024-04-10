Feature: As a Player I want to be able to shoot the laser so that I can see if I have solved the puzzle

  Scenario: Shooting the laser, the level is solved
    Given an empty board configuration
    And a laserPiece with orientation = "up" and with position x = 0, y = 0
    And a DoubleMirror with orientation = "up" and with position x = 0, y = 1
    And a TargetAndMirror with orientation = "right", with position x = 1, y = 1 and AmITarget = "true"
    When laserPiece is fired
    Then a status of "LevelSolved" has been raised
    
  Scenario: Shooting laser, hits the wall, therefore fails
    Given an empty board configuration
    And a laserPiece with orientation = "up" and with position x = 0, y = 0
    When laserPiece is fired
    Then a status of "laserHitsWall" has been raised

  Scenario: Shooting laser crashes on piece, therefore fails
    Given an empty board configuration
    And a laserPiece with orientation = "up" and with position x = 0, y = 0
    And a TargetAndMirror with orientation = "left", with position x = 0, y = 1
    When laserPiece is fired
    Then a status of "LaserHitsCrashableSideOfPiece" has been raised

  Scenario: Lasershot hits all targets, but not all tokens and therefore fails.
    Given an empty initial board
    And a laserPiece with orientation = "up" and with position x = 0, y = 0
    And a "MirrorPiece" with orientation = "up" and with position x = 5, y = 5
    And a TargetAndMirror with orientation = "right", with position x = 0, y = 1 and AmITarget = "true"
    When laserPiece is fired
    Then a status of "NotAllTokensHit" has been raised

  Scenario: Lasershot hits all tokens, but not all targets and therefore fails.
    Given an empty initial board
    And a laserPiece with orientation = "up" and with position x = 0, y = 0
    And a TargetAndMirror with orientation = "right", with position x = 0, y = 1 and AmITarget = "true"
    And a TargetAndMirror with orientation = "right", with position x = 1, y = 1 and AmITarget = "true"
    When laserPiece is fired
    Then a status of "NotAllTokensHit" has been raised
