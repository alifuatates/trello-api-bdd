# Trello API BDD Automation

This project provides a **BDD (Behavior Driven Development)** test automation framework for **Trello API** using:

- Java 21
- Maven
- Cucumber (BDD)
- Rest-Assured
- JUnit 5
- Allure Reports
- Log4j2 for request/response logging

---

## 🚀 Project Structure

```
src
 ├── main
 │    └── java
 │         └── com.example.trello.client   → Rest client
 └── test
      ├── java
      │    └── com.example.trello.steps    → Step definitions (Cucumber)
      │    └── com.example.trello.services → Service layer
      │    └── com.example.trello.support  → Context and utils
      └── resources
           └── features                    → Gherkin feature files
```

---

## ⚙️ Requirements

- Java 21+ installed
- Maven 3.9+ installed
- A valid **Trello API Key** and **Token**

You can generate them from here:  
👉 [Trello API Key & Token](https://trello.com/app-key)

---

## 🔑 Environment Variables Setup

### Mac / Linux
Add the following to your `~/.zshrc` or `~/.bashrc` file:

```bash
export TRELLO_KEY=your_key_here
export TRELLO_TOKEN=your_token_here
```

Then reload your shell:

```bash
source ~/.zshrc
```

### Windows (PowerShell)

```powershell
setx TRELLO_KEY "your_key_here"
setx TRELLO_TOKEN "your_token_here"
```

⚠️ After setting variables, restart IntelliJ IDEA (or your terminal) so that the tests can access them.

---

## ▶️ Running the Tests

Execute:

```bash
mvn clean test
```

You should see request/response logs in the console and also stored in `logs/app.log`.

---

## 📊 Reports

### Allure Report
To generate and open the Allure report:

```bash
mvn allure:serve
```
---

## 🛠 Notes

- If you get `401 Unauthorized`, check that your environment variables are correctly set.
- If running from IntelliJ, ensure your Run/Debug configuration inherits environment variables.  
