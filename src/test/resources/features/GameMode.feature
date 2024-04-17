Feature: As a player I want to be able to choose a game mode, so that the game loads that mode

  Scenario: Choosing campaign mode as a game mode
    Given a game where a game mode has not been chosen
    When "CampaignMode" is selected
    Then the first level has been loaded into the game engine
    And the game engine has 3 lives

  Scenario: Choosing random level mode
    Given a game where a game mode has not been chosen
    When "RandomLevelMode" is selected with "EASY" difficulty
    Then a random level of "EASY" difficulty has been loaded

  Scenario: Finishing a level in campaign mode
    Given a game in "CampaignMode" on level 1
    And the level is not the final level
    And the game engines board is equal to the solution board of level 1
    When the solution is checked
    Then the level after level 1 has been loaded

  Scenario: Finishing the final level in campaign mode
    Given a game in "CampaignMode" on the final level
    And the game engines board is equal to the solution board of the final level
    When the solution is checked
    Then a state of "CampaignModeCompleted" has been raised

  Scenario: Finishing a level in random level mode
    Given a game in "RandomLevelMode" on level 1
    And the game engines board is equal to the solution board of level 1
    When the solution is checked
    Then a state of "RandomLevelCompleted" has been raised

  Scenario: Failing a level with lives left in campaign mode
    Given a game in "CampaignMode" on level 1
    And the game engines board is not equal to the solution board of level 1
    And the game engines number of lives is 3
    When the solution is checked
    Then the level 2 has been reloaded into the game engine
    And the game engines number of lives is decreased by 1

  Scenario: Failing a level with one life left in campaign mode
    Given a game in "CampaignMode" on level 1
    And the game engines board is not equal to the solution board of level 1
    And the game engines number of lives is 1
    When the solution is checked
    Then a state of "CampaignModeFailed" has been raised

  Scenario: Failing a level in random level mode
    Given a game in "RandomLevelMode" on level 1
    And the game engines board is not equal to the solution board of level 2
    When the solution is checked
    Then a state of "RandomLevelFailed" has been raised