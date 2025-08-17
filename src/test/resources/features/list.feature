Feature: Manage Trello lists

  Scenario: Create list on a board
    Given a board exists named "Board for List"
    When I create a list named "To Do" on the board
    Then the list should be created
    And I delete the board
    Then The response status code should be "200"
