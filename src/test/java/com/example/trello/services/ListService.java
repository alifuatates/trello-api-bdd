package com.example.trello.services;

import com.example.trello.client.TrelloClient;
import io.restassured.response.Response;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;

public class ListService {
    private static final Logger logger = LogManager.getLogger(ListService.class);
    private final TrelloClient client = new TrelloClient();

    public Response createList(String name, String boardId) {
        logger.info("Creating list '{}' on board {}", name, boardId);
        Response res = client.post("/lists", Map.of("name", name, "idBoard", boardId));
        logger.debug("Create list response: {}", res.getBody().asString());
        return res;
    }
}
