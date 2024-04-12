Feature: As a Player I want to be able to shoot the laser so that I can see if I have solved the puzzle

  Scenario: Shooting the laser, the level is solved
    Given an empty board configuration
    And a laserPiece with orientation = "UP" and with position x = 0, y = 0
    And a TargetAndMirror with orientation = "UP", with position x = 0, y = 1 and AmITarget = "true"
    And a GameEngine that knows the board
    When laserPiece is fired
    Then a LaserStatus of "LevelSolved" has been raised
    
  Scenario: Shooting laser, hits the wall, therefore fails
    Given an empty board configuration
    And a laserPiece with orientation = "UP" and with position x = 0, y = 0
    And a GameEngine that knows the board
    When laserPiece is fired
    Then a LaserStatus of "LaserHitsWall" has been raised

  Scenario: Shooting laser crashes on piece, therefore fails
    Given an empty board configuration
    And a laserPiece with orientation = "UP" and with position x = 0, y = 0
    And a TargetAndMirror with orientation = "LEFT", with position x = 0, y = 1 and AmITarget = "false"
    And a GameEngine that knows the board
    When laserPiece is fired
    Then a LaserStatus of "LaserHitsCrashableSideOfPiece" has been raised


  Scenario: Lasershot hits all targets, but not all tokens and therefore fails.
    Given an empty board configuration
    And a laserPiece with orientation = "UP" and with position x = 0, y = 0
    And a TargetAndMirror with orientation = "LEFT", with position x = 4, y = 4 and AmITarget = "false"
    And a TargetAndMirror with orientation = "UP", with position x = 0, y = 1 and AmITarget = "true"
    And a GameEngine that knows the board
    When laserPiece is fired
    Then a LaserStatus of "NotAllTokensWasHit" has been raised


  Scenario: Lasershot hits all tokens, but not all targets and therefore fails.
    Given an empty board configuration
    And a laserPiece with orientation = "UP" and with position x = 0, y = 0
    And a TargetAndMirror with orientation = "RIGHT", with position x = 0, y = 1 and AmITarget = "true"
    And a TargetAndMirror with orientation = "RIGHT", with position x = 1, y = 1 and AmITarget = "true"
    And a GameEngine that knows the board
    When laserPiece is fired
    Then a LaserStatus of "NotAllTargetsWasHit" has been raised

