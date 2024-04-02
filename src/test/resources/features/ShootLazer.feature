Feature: As a Player I want to be able to shoot the laser so that I can see if I have solved the puzzle

  Scenario: Shooting the lazer, the level is solved
    Given a level with an empty board
    And a LazerPiece with orientation = "up" and with position x = 0, y = 0
    And a "MirrorPiece" with orientation = "up" and with position x = 0, y = 1
    And a TargetPiece with orientation = "right" and with position x = 1, y = 1
    And x = 1 TargetPieces to be hit
    When LazerPiece is fired
    Then a status of "LevelSolved" has been raised


  Scenario: Shooting lazer, but it hits itself and therefore fails
    Given a level with an empty board
    And a LazerPiece with orientation = "up" and with position x = 0, y = 0
    And a "MirrorPiece" with orientation = "up" and with position x = 0, y = 1
    And a "MirrorPiece" with orientation = "right" and with position x = 1, y = 1
    And a "MirrorPiece" with orientation = "up" and with position x = 1, y = 0
    When LazerPiece is fired
    Then a status of "LazerHitsItself" has been raised

  Scenario: Shooting lazer, hits the wall, therefore fails
    Given a level with an empty board
    And a LazerPiece with orientation = "up" and with position x = 0, y = 0
    When LazerPiece is fired
    Then a status of "LazerHitWall" has been raised

  Scenario: Shooting lazer, does hit all targets, but hits all tokens, therefore fails
    Given a level with an empty board
    And a LazerPiece with orientation = "up" and with position x = 0, y = 0
    And a "MirrorPiece" with orientation = "up" and with position x = 5, y = 5
    And a TargetPiece with orientation = "up" and with position x = 0, y = 1
    And x = 1 TargetPieces to be hit
    When LazerPiece is fired
    Then a status of "LevelNotSolvedMustHitAllTargetPieces" has been raised

  Scenario: Shooting lazer, hits invalid side of piece, therefore fails
    Given a level with an empty board
    And a LazerPiece with orientation = "up" and with position x = 0, y = 0
    And a "TargetPiece" with orientation = "left", with position x = 0, y = 1 and an attribute of invalid side
    When LazerPiece is fired
    Then a status of "LazerHitInvalidSideOfPiece" has been raised
