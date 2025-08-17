Feature: Trello Board and Card CRUD operation

  Scenario: Full CRUD flow on Trello board and cards
    Given I create a board named "Study Case"
    When I create two cards in the board
    And I update one of the cards randomly
    Then I delete both cards
    And I delete the board
    Then The response status code should be "200"