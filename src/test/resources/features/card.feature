Feature: Manage Trello cards

  Scenario: Create and delete a card
    Given a board with a list named "To Do" exists
    When I create a card named "Sample Card" in that list
    Then the card should be created and then deleted
    And I delete the board
    Then The response status code should be "200"
