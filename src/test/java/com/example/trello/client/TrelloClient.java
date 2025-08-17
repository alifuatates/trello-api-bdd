package com.example.trello.client;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import java.util.Map;

import static io.restassured.RestAssured.given;

public class TrelloClient {
    private static final Logger logger = LogManager.getLogger(TrelloClient.class);
    private final RequestSpecification spec;

    public TrelloClient() {
        String key = System.getenv("TRELLO_KEY");
        String token = System.getenv("TRELLO_TOKEN");

        spec = new RequestSpecBuilder()
                .setBaseUri("https://api.trello.com/1")
                .addQueryParam("key", key)
                .addQueryParam("token", token)
                .build();

        logger.info("TrelloClient initialized with base URI {}", "https://api.trello.com/1");
    }

    public Response get(String path) {
        logger.info("Sending GET request to {}", path);
        return given()
                .spec(spec)
                .log().uri()
                .when()
                .get(path);
    }

    public Response post(String path, Map<String, ?> params) {
        logger.info("Sending POST request to {} with params {}", path, params);
        return given()
                .spec(spec)
                .contentType(ContentType.JSON)
                .queryParams(params)
                .log().uri()
                .when()
                .post(path);
    }

    public Response put(String path, Map<String, ?> params) {
        logger.info("Sending PUT request to {} with params {}", path, params);
        return given()
                .spec(spec)
                .queryParams(params)
                .log().uri()
                .when()
                .put(path);
    }

    public Response delete(String path) {
        logger.info("Sending DELETE request to {}", path);
        return given()
                .spec(spec)
                .log().uri()
                .when()
                .delete(path);
    }
}
