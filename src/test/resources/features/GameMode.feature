Feature: As a player I want to be able to choose a game mode, so that the game loads that mode

  Scenario: Choosing campaign mode as a game mode
    Given a game where a game mode has not been chosen
    When "CampaignMode" is selected with campaign1
    Then the first level of campaign1 has been loaded into the game engine
    And the game engine has loaded campaign1

  Scenario: Choosing random level mode
    Given a game where a game mode has not been chosen
    When "RandomLevelMode" is selected with "Easy" difficulty
    Then a random level of "Easy" difficulty has been loaded

  Scenario: Choosing specific level mode
    Given a game where a game mode has not been chosen
    When "SpecificLevelMode" is selected with level1 as level
    Then the game engine has loaded level1

  Scenario: Finishing a level in campaign mode
    Given a game in "CampaignMode" on level 1 of campaign1
    And the level is not the final level
    And the game engines configuration is a valid solution to this level
    When the solution is checked
    Then the level after level 1 has been loaded
    And a state of "CampaignLevelSolved" has been raised

  Scenario: Finishing the final level in campaign mode
    Given a game in "CampaignMode" on the final level of campaign2
    And the game engines configuration is a valid solution to the final level
    When the solution is checked
    Then a state of "CampaignModeCompleted" has been raised

  Scenario: Finishing a level in random level mode
    Given a game in "RandomLevelMode" on level 1
    And the game engines configuration is a valid solution to this level
    When the solution is checked
    Then a state of "RandomLevelCompleted" has been raised

  Scenario: Finishing a level in specific level mode
    Given a game in "SpecificLevelMode" on level 1
    And the game engines configuration is a valid solution to this level
    When the solution is checked
    Then a state of "SpecificLevelCompleted" has been raised

  Scenario: Failing a level with lives left in campaign mode
    Given a game in "CampaignMode" on level 2 of campaign1
    And the game engines configuration is not a valid solution
    And the game engines number of lives is 3
    When the solution is checked
    Then the current level has been reloaded into the game engine
    And the game engines number of lives has been decreased by 1
    And a state of "CampaignLevelFailed" has been raised

  Scenario: Failing a level with one life left in campaign mode
    Given a game in "CampaignMode" on level 1 of campaign1
    And the game engines configuration is not a valid solution
    And the game engines number of lives is 1
    When the solution is checked
    Then a state of "CampaignModeFailed" has been raised

  Scenario: Failing a level in random level mode
    Given a game in "RandomLevelMode" on level 1
    And the game engines configuration is not a valid solution
    When the solution is checked
    Then a state of "RandomLevelFailed" has been raised

  Scenario: Failing a level in specific level mode
    Given a game in "SpecificLevelMode" on level 1
    And the game engines configuration is not a valid solution
    When the solution is checked
    Then a state of "SpecificLevelFailed" has been raised

  Scenario: Loading a bonus level
    Given a game in "SpecificLevelMode" on bonus level 1
    And the game engines configuration is not a valid solution
    When the solution is checked
    Then a state of "SpecificLevelFailed" has been raised
