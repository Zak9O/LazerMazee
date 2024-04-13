Feature: As a player I want to be able to choose a game mode, so that the game loads that mode

  Scenario: Choosing campaign mode as a game mode
    Given that a game mode has not been chosen
    When "CampaignMode" is selected
    Then the first level has been loaded into the game engine

  Scenario: Choosing random level mode
    Given that a game mode has not been chosen
    When "RandomLevelMode" is selected with "HARD" difficulty
    Then a random level of "HARD" difficulty has been loaded

  Scenario: Finishing a level in campaign mode
    Given a game in "CampaignMode"
    And the game engines board is equal to the current levels solution board
    When the laser is shot
    Then the next level has been loaded into the game engine

  Scenario: Finishing a level in random level mode
    Given a game in "RandomLevelMode"
    And the game engines board is equal to the current levels solution board
    When the laser is shot
    Then a state of "RandomLevelCompleted" has been raised

  Scenario: Failing a level for the first or second time in either mode
    Given a game in "CampaignMode"
    And the game engines board is not equal to the current levels solution board
    And the game engines number of fails is 1
    When the laser is shot
    Then the current level has been reloaded into the game engine

  Scenario: Failing a level for the third time in either mode
    Given a game in "CampaignMode"
    And the game engines board is not equal to the current levels solution board
    And the game engines number of fails is 3
    When the laser is shot
    Then a state of "CampaignModeFailed" has been raised