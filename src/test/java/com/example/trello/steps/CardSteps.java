package com.example.trello.steps;

import com.example.trello.services.BoardService;
import com.example.trello.services.CardService;
import com.example.trello.services.ListService;
import com.example.trello.support.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CardSteps {
    private static final Logger log = LoggerFactory.getLogger(CardSteps.class);

    private final BoardService boardService = new BoardService();
    private final ListService listService = new ListService();
    private final CardService cardService = new CardService();
    private final TestContext context;

    public CardSteps(TestContext context) {
        this.context = context;
    }

    @Given("a board with a list named {string} exists")
    public void aBoardWithAListNamedExists(String listName) {
        log.info("Step: Create board for card scenario");
        Response boardRes = boardService.createBoard("Case Study Board");
        Assertions.assertTrue(boardRes.statusCode() == 200 || boardRes.statusCode() == 201);
        String boardId = boardRes.jsonPath().getString("id");
        context.put("boardId", boardId);
        log.info("Board created id={}", boardId);

        Response listRes = listService.createList(listName, boardId);
        Assertions.assertTrue(listRes.statusCode() == 200 || listRes.statusCode() == 201);
        String listId = listRes.jsonPath().getString("id");
        context.put("listId", listId);
        log.info("List created id={}", listId);
    }

    @When("I create a card named {string} in that list")
    public void iCreateACardNamedInThatList(String cardName) {
        String listId = context.get("listId");
        log.info("Step: Create card '{}' in list {}", cardName, listId);

        Response res = cardService.createCard(listId, cardName);
        Assertions.assertTrue(res.statusCode() == 200 || res.statusCode() == 201);
        String cardId = res.jsonPath().getString("id");
        context.put("cardId", cardId);
        log.info("Card created id={}", cardId);
    }

    @Then("the card should be created and then deleted")
    public void theCardShouldBeCreatedAndThenDeleted() {
        String cardId = context.get("cardId");
        log.info("Step: Delete created card {}", cardId);
        Assertions.assertNotNull(cardId, "Card ID should not be null");

        Response del = cardService.deleteCard(cardId);
        Assertions.assertTrue(del.statusCode() == 200 || del.statusCode() == 202);
    }
}
