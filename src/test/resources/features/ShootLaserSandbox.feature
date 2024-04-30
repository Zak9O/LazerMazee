Feature: As a Player I want to be able to shoot the laser in any direction so that I can see if I have solved the puzzle in sandbox mode

  Scenario: Shoot laser that goes upwards
    Given an empty sandbox board s
    And standard test settings s
    And a "LaserPiece" that is placed on the board with position x="0", y="0" and with orientation = "90" s
    When the configuration is verified for 0 target s
    Then a status of "LaserOutOfBounds" is raised s
    And the laser has increasing y coordinate s

  Scenario: Shoot laser to crash on a TargetAndMirror
    Given an empty sandbox board s
    And standard test settings s
    And a "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "45" s
    And a "TargetAndMirror" piece that is placed on the board with position x="80", y="80" and with orientation = "125" s
    When the configuration is verified for 0 target s
    Then a status of "LaserCrashedIntoPiece" is raised s

  Scenario: Shoot laser to hit target on a TargetAndMirror
    Given an empty sandbox board s
    And standard test settings s
    And a "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "45" s
    And a "TargetAndMirror" piece that is placed on the board with position x="80", y="80" and with orientation = "45" s
    When the configuration is verified for 1 target s
    Then a status of "Ok" is raised s

  Scenario: Shoot laser to reflect on a DoubleMirror
    Given an empty sandbox board s
    And standard test settings s
    And a "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "90" s
    And a "DoubleMirror" piece that is placed on the board with position x="5", y="106" and with orientation = "45" s
    When the configuration is verified for 0 target s
    Then a status of "LaserCrashedIntoPiece" is raised s


  Scenario: Shoot laser into horizontal Beam Splitter, so one laser go up and the other down
    Given an empty sandbox board s
    And standard test settings s
    And a "LaserPiece" that is placed on the board with position x="1", y="5" and with orientation = "90" s
    And a "BeamSplitter" piece that is placed on the board with position x="1", y="107" and with orientation = "45" s
    When the configuration is verified for 0 target s
    Then a status of "LaserCrashedIntoPiece" is raised s
    Then the laser will be split into two lasers that end in the points x="1", y="600" and x="1", y="40" s

  Scenario: Shoot laser into Flicker, so that laser is flicked to the side
    Given an empty sandbox board s
    And standard test settings s
    And a "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "90" s
    And a "Flicker" piece that is placed on the board with position x="5", y="107" and with orientation = "45" s
    When the configuration is verified for 0 target s
    Then a status of "LaserOutOfBounds" is raised s
    And the x coordinate will decrease after the flicker is hit s

  Scenario: Shoot laser into Wall, so that the laser stops
    Given an empty sandbox board s
    And standard test settings s
    And a "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "90" s
    And a "Wall" piece that is placed on the board with position x="5", y="107" and with orientation = "45" s
    When the configuration is verified for 0 target s
    Then a status of "Ok" is raised s

  Scenario: Not all targets were hit
    Given an empty sandbox board s
    And standard test settings s
    And a "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "90" s
    When the configuration is verified for 0 target s
    Then a status of "LaserOutOfBounds" is raised s

  Scenario: Not all tokens were hit
    Given an empty sandbox board s
    And standard test settings s
    And a "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "45" s
    And a "TargetAndMirror" piece that is placed on the board with position x="80", y="80" and with orientation = "45" s
    And a "TargetAndMirror" piece that is placed on the board with position x="500", y="500" and with orientation = "90" s
    When the configuration is verified for 0 target s
    Then a status of "NotAllTokensHit" is raised s




    
    


    





