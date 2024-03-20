Feature: Player can move pieces on the board

  Scenario: moveable piece from inventory → ok position

    Given a level with an empty board and a piece in the inventory
    When player sets that piece at board position x = 0, y = 0
    Then save that piece at board position x = 0, y = 0

  Scenario: moveable piece on board → ok board position

   Given a level with an empty board and a piece in the inventory
    And a moveable piece placed at board position x = 1, y = 1
    When player moves that piece to board position x = 0, y = 0
    Then save that piece at board position x = 0, y = 0

  Scenario: non-moveable piece on board

   Given a level with an empty board and a piece in the inventory
    And a non-moveable piece on the board at position x = 0, y = 0
    When player tries to move that piece
    Then alert the player that piece is non-moveable

  Scenario: moveable piece on board → out of bounds

   Given a level with an empty board and a piece in the inventory
    And a moveable piece placed at board position x = 1, y = 1
    When player moves that piece to board position “out of bounds”
    Then alert the player that piece was moved “out of bounds”

  Scenario: moveable piece on board → occupied board position

   Given a level with an empty board and a piece in the inventory
    And a moveable piece A placed at board position x = 1, y = 1
    And a another piece B placed at board position x = 1, y = 1
    When player moves piece A to board position x = 1, y = 1
    Then alert the player that piece was move to an occipied board position

  Scenario: moveable piece from inventory → occupied board position

   Given a level with an empty board and a piece in the inventory
    And a movable piece from the player's inventory
    When player attempts to place the piece on an already occupied board position x = 0, y = 0
    Then alert the player that piece was move to an occipied board position

  Scenario: moveable piece from inventory → out of bounds

   Given a level with an empty board and a piece in the inventory
    And a moveable piece placed from player’s inventory
    When player moves that piece to board position “out of bounds”
    Then alert the player that piece was moved “out of bounds”