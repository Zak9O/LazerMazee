Feature: As a player I want to be able to play multiplayer mode, so that I can play with my friends


  Scenario: Ending a game
    Given a running server
    And client1 is connected to the server
    And client2 is connected to the server
    And a running game
    When client1 ends the game
    Then client1 and client2 receives a game with a status "ENDED"

  Scenario: Joining a game
    Given a running server
    And client1 is connected to the server
    When client2 joins the server
    Then client1 receives a game with two players

  Scenario: Starting a game
    Given a running server
    And client1 is connected to the server
    And client2 is connected to the server
    When client1 starts a game
    Then client1 and client2 receives a game with a status "RUNNING"

  Scenario: Use of singleton
    Given a running server
    And client1 is connected to the server with singleton
    When client1 starts a game
    Then client1 receives a game with a status "RUNNING"
    Then client1 ends the game to clean up
