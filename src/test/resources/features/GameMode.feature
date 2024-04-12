Feature: As a player I want to be able to choose a game mode, so that the game loads that mode

  Scenario: Choosing campaign mode as a game mode
    Given a fresh game engine
    When "CampaignMode" is selected
    Then the first level has been loaded into the game engine

  Scenario: Choosing random level mode
    Given a fresh game engine
    And "RandomLevelMode" is selected
    When the "HARD" difficulty is selected
    Then a random level of "HARD" difficoulty has been loaded

  Scenario: Finishing a level in campaign mode
    Given a game engine in campaign mode
    And the game engines board is equal to the current levels solution board
    When the laser is shot
    Then the next level has been loaded into the game engine

  Scenario: Finishing a level in random level mode
    Given a game engine in "RandomLevelMode"
    And the game engines board is equal to the current levels solution board
    When the laser is shot
    Then a state of "RandomLevelCompleted" has been raised

  Scenario: Failing a level for the first or second time in either mode
    Given a game engine in "CampaignMode"
    And the game engines board is not equal to the current levels solution board
    And the game engines number of fails is 1
    When the laser is shot
    Then the current level has been reloaded into the game engine

  Scenario: Failing a level for the third time in either mode
    Given a game engine in "CampaignMode"
    And the game engines board is not equal to the current levels solution board
    And the game engines number of fails is 3
    When the laser is shot
    Then a state of "CampaignModeFailed" has been raised