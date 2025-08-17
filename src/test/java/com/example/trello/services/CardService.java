package com.example.trello.services;

import com.example.trello.client.TrelloClient;
import io.restassured.response.Response;

import java.util.HashMap;
import java.util.Map;

public class CardService {
    private final TrelloClient client = new TrelloClient();

    public Response createCard(String listId, String name) {
        Map<String, Object> params = new HashMap<>();
        params.put("idList", listId);
        params.put("name", name);
        return client.post("/cards", params);
    }

    public Response updateCard(String cardId, String newName) {
        Map<String, Object> params = new HashMap<>();
        params.put("name", newName);
        return client.put("/cards/" + cardId, params);
    }

    public Response deleteCard(String cardId) {
        return client.delete("/cards/" + cardId);
    }
}
