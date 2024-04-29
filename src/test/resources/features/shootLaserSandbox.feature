Feature: As a player i want to be certain of the logic of pieces, so that i can predict if my solution will be correct.

  Scenario: Shoot laser that goes upwards
    Given an empty sandbox board s
    Given standard test settings s
    Given a PIECE_ONE that is of type "LaserPiece" that is placed on the board with position x="0", y="0" and with orientation = "90" s
    When the configuration is verified for 0 target s
    Then a status of "LaserOutOfBounds" is raised s
    Then the laser has increasing y coordinate s

  Scenario: Shoot laser to crash on a TargetAndMirror
    Given an empty sandbox board s
    Given standard test settings s
    Given a PIECE_ONE that is of type "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "45" s
    Given a PIECE_TWO that is of type "TargetAndMirror" that is placed on the board with position x="80", y="80" and with orientation = "125" s
    When the configuration is verified for 0 target s
    Then a status of "LaserCrashedIntoPiece" is raised s

  Scenario: Shoot laser to hit target on a TargetAndMirror
    Given an empty sandbox board s
    Given standard test settings s
    Given a PIECE_ONE that is of type "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "45" s
    Given a PIECE_TWO that is a target placed on the board with position x="80", y="80" and with orientation = "45" s
    When the configuration is verified for 1 target s
    Then a status of "Ok" is raised s

  Scenario: Shoot laser to reflect on a DoubleMirror
    Given an empty sandbox board s
    Given standard test settings s
    Given a PIECE_ONE that is of type "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "90" s
    Given a PIECE_TWO that is of type "DoubleMirror" that is placed on the board with position x="5", y="106" and with orientation = "45" s
    When the configuration is verified for 0 target s
    Then a status of "LaserCrashedIntoPiece" is raised s


  Scenario: Shoot laser into horisontal Beamsplitter, so one laser go up and the other down
    Given an empty sandbox board s
    Given standard test settings s
    Given a PIECE_ONE that is of type "LaserPiece" that is placed on the board with position x="1", y="5" and with orientation = "90" s
    Given a PIECE_TWO that is of type "BeamSplitter" that is placed on the board with position x="1", y="107" and with orientation = "45" s
    When the configuration is verified for 0 target s
    Then a status of "LaserCrashedIntoPiece" is raised s
    Then the laser will be split into two lasers that end in the points x="1", y="600" and x="1", y="40" s

  Scenario: Shoot laser into Flicker, so that laser is flicked to the side
    Given an empty sandbox board s
    Given standard test settings s
    Given a PIECE_ONE that is of type "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "90" s
    Given a PIECE_TWO that is of type "Flicker" that is placed on the board with position x="5", y="107" and with orientation = "45" s
    When the configuration is verified for 0 target s
    Then a status of "LaserOutOfBounds" is raised s
    Then the x coordinate will decrease after the flicker is hit s

  Scenario: Shoot laser into Wall, so that the laser stops
    Given an empty sandbox board s
    Given standard test settings s
    Given a PIECE_ONE that is of type "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "90" s
    Given a PIECE_TWO that is of type "Wall" that is placed on the board with position x="5", y="107" and with orientation = "45" s
    When the configuration is verified for 0 target s
    Then a status of "Ok" is raised s

  Scenario: Not all targets were hit
    Given an empty sandbox board s
    Given standard test settings s
    Given a PIECE_ONE that is of type "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "90" s
    When the configuration is verified for 0 target s
    Then a status of "LaserOutOfBounds" is raised s

  Scenario: Not all tokens were hit
    Given an empty sandbox board s
    Given standard test settings s
    Given a PIECE_ONE that is of type "LaserPiece" that is placed on the board with position x="5", y="5" and with orientation = "45" s
    Given a PIECE_TWO that is a target placed on the board with position x="80", y="80" and with orientation = "45" s
    Given a PIECE_TWO that is of type "TargetAndMirror" that is placed on the board with position x="500", y="500" and with orientation = "90" s
    When the configuration is verified for 0 target s
    Then a status of "NotAllTokensHit" is raised s




    
    


    





