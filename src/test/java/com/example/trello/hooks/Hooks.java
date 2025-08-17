package com.example.trello.hooks;

import com.example.trello.support.TestContext;
import io.cucumber.java.Scenario;
import io.cucumber.java.After;
import io.cucumber.java.Before;

public class Hooks {
    private final TestContext context;

    public Hooks(TestContext context) {
        this.context = context;
    }

    @Before
    public void beforeScenario(Scenario scenario) {
        com.example.trello.util.EnvWriter.writeOnce();
        // You can log or init something here if needed
    }

    @After
    public void afterScenario(Scenario scenario) {
        // Best-effort cleanup hints could be placed in steps for explicit control
    }
}
