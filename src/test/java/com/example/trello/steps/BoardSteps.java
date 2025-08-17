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

import java.util.Random;

public class BoardSteps {
    private static final Logger log = LoggerFactory.getLogger(BoardSteps.class);

    private final BoardService boardService = new BoardService();
    private final ListService listService = new ListService();
    private final CardService cardService = new CardService();
    private final TestContext context;
    private Response lastResponse;


    public BoardSteps(TestContext context) {
        this.context = context;
    }

    @Given("I create a board named {string}")
    public void iCreateABoardNamed(String name) {
        log.info("Step: Create board named '{}'", name);
        Response res = boardService.createBoard(name);
        Assertions.assertTrue(res.statusCode() == 200 || res.statusCode() == 201,
                "Unexpected status: " + res.statusCode());
        String boardId = res.jsonPath().getString("id");
        log.info("Board created with id={}", boardId);
        context.put("boardId", boardId);

        // create a default list to be used by card steps in this scenario flow
        Response listRes = listService.createList("To Do", boardId);
        Assertions.assertTrue(listRes.statusCode() == 200 || listRes.statusCode() == 201);
        String listId = listRes.jsonPath().getString("id");
        log.info("Default list created with id={}", listId);
        context.put("listId", listId);
    }

    @When("I create two cards in the board")
    public void iCreateTwoCardsInTheBoard() {
        String listId = context.get("listId");
        log.info("Step: Create two cards in list {}", listId);

        Response c1 = cardService.createCard(listId, "Card One");
        Response c2 = cardService.createCard(listId, "Card Two");

        Assertions.assertTrue(c1.statusCode() == 200 || c1.statusCode() == 201);
        Assertions.assertTrue(c2.statusCode() == 200 || c2.statusCode() == 201);

        context.put("cardId1", c1.jsonPath().getString("id"));
        context.put("cardId2", c2.jsonPath().getString("id"));
        log.info("Cards created: {}, {}", context.get("cardId1"), context.get("cardId2"));
    }

    @When("I update one of the cards randomly")
    public void iUpdateOneOfTheCardsRandomly() {
        String card1 = context.get("cardId1");
        String card2 = context.get("cardId2");
        String chosen = new Random().nextBoolean() ? card1 : card2;

        log.info("Step: Update randomly chosen card {}", chosen);
        Response upd = cardService.updateCard(chosen, "Updated Card");
        Assertions.assertEquals(200, upd.statusCode());
    }

    @Then("I delete both cards")
    public void iDeleteBothCards() {
        String card1 = context.get("cardId1");
        String card2 = context.get("cardId2");
        log.info("Step: Delete cards {}, {}", card1, card2);

        Response d1 = cardService.deleteCard(card1);
        Response d2 = cardService.deleteCard(card2);

        Assertions.assertTrue(d1.statusCode() == 200 || d1.statusCode() == 202);
        Assertions.assertTrue(d2.statusCode() == 200 || d2.statusCode() == 202);
    }

    @Then("I delete the board")
    public void iDeleteTheBoard() {
        String boardId = context.get("boardId");
        log.info("Step: Delete board {}", boardId);
        lastResponse = boardService.deleteBoard(boardId);

    }

    @Then("The response status code should be {string}")
    public void theResponseStatusCodeShouldBe(String expectedStatus) {
        Assertions.assertNotNull(lastResponse,
                "No response found. Did you forget to send a request before checking status?");
        int actual = lastResponse.statusCode();
        Assertions.assertEquals(Integer.parseInt(expectedStatus), actual,
                "Unexpected status code: " + actual);
    }
}