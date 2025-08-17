package com.example.trello.steps;

import com.example.trello.services.BoardService;
import com.example.trello.services.ListService;
import com.example.trello.support.TestContext;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ListSteps {
    private static final Logger log = LoggerFactory.getLogger(ListSteps.class);

    private final BoardService boardService = new BoardService();
    private final ListService listService = new ListService();
    private final TestContext context;

    public ListSteps(TestContext context) {
        this.context = context;
    }

    @Given("a board exists named {string}")
    public void aBoardExistsNamed(String boardName) {
        log.info("Step: Create board named '{}'", boardName);
        Response res = boardService.createBoard(boardName);
        Assertions.assertTrue(res.statusCode() == 200 || res.statusCode() == 201);
        String boardId = res.jsonPath().getString("id");
        context.put("boardId", boardId);
        log.info("Board created id={}", boardId);
    }

    @When("I create a list named {string} on the board")
    public void iCreateAListNamedOnTheBoard(String listName) {
        String boardId = context.get("boardId");
        log.info("Step: Create list '{}' on board {}", listName, boardId);
        Response res = listService.createList(listName, boardId);
        Assertions.assertTrue(res.statusCode() == 200 || res.statusCode() == 201);
        context.put("listId", res.jsonPath().getString("id"));
    }

    @Then("the list should be created")
    public void theListShouldBeCreated() {
        String listId = context.get("listId");
        log.info("Assert list created id={}", listId);
        Assertions.assertNotNull(listId);
    }
}
