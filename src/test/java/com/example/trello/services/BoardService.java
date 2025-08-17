package com.example.trello.services;

import com.example.trello.client.TrelloClient;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;

public class BoardService {
    private static final Logger logger = LogManager.getLogger(BoardService.class);
    private final TrelloClient client = new TrelloClient();

    public Response createBoard(String name) {
        logger.info("Creating board with name: {}", name);
        Response res = client.post("/boards/", Map.of("name", name));
        logger.debug("Create board response: {}", res.getBody().asString());
        return res;
    }

    public Response getBoard(String boardId) {
        logger.info("Fetching board with id: {}", boardId);
        return client.get("/boards/" + boardId);
    }

    public Response updateBoard(String boardId, String newName) {
        logger.info("Updating board with id: {} to new name: {}", boardId, newName);
        return client.put("/boards/" + boardId, Map.of("name", newName));
    }

    public Response deleteBoard(String boardId) {
        logger.info("Deleting board with id: {}", boardId);
        return client.delete("/boards/" + boardId);
    }

}
