<div align="center">

[![Run Unit Tests](https://github.com/Tyro-sc/tyro-starters/actions/workflows/unit-tests.yml/badge.svg)](https://github.com/Tyro-sc/tyro-starters/actions/workflows/unit-tests.yml)
[![Java 17+](https://img.shields.io/badge/Java-17%2B-blue.svg)](https://adoptium.net/)
[![Groovy 6](https://img.shields.io/badge/Groovy-6.0.2-4298B8.svg)](https://groovy-lang.org/)
[![Tyro 1.8.0](https://img.shields.io/badge/Tyro-1.8.0-2ea44f.svg)](https://github.com/Tyro-sc/tyro)
[![License: Apache 2.0](https://img.shields.io/badge/License-Apache%202.0-green.svg)](https://www.apache.org/licenses/LICENSE-2.0)

# Tyro Starters

**Ready-to-use Maven project templates for functional web UI testing with [Tyro](https://github.com/Tyro-sc/tyro).**

[Documentation](https://docs.tyro.sc/) · [Tyro Repository](https://github.com/Tyro-sc/tyro) · [Live Demo Page](https://tyro-sc.github.io/tyro-starters/)

</div>

---

## Purpose

**Tyro** is an expressive, Groovy-based functional web UI testing framework that models web interfaces as semantic components (`Form`, `Field`, `Dropdown`, `Button`, etc.) instead of brittle low-level selectors.

This repository provides **self-contained starter projects** pre-configured with Tyro, Groovy 6, JUnit 6, and [WebDriverManager](https://bonigarcia.dev/webdrivermanager/) so you can:

- Explore Tyro's DSL and assertions against a [live sample login form](https://tyro-sc.github.io/tyro-starters/) in minutes.
- Bootstrap your own functional test suite by copying the template that matches your testing style.
- Run tests locally in Chrome/Firefox or inside Docker containers in CI with zero manual driver setup.

---

## Available Starters

| Starter | Testing Style | Stack | Best For |
| :--- | :--- | :--- | :--- |
| [`junit6-webdrivermanager`](./junit6-webdrivermanager) | Specification tests (JUnit 6) | Tyro `1.8.0`, Groovy `6.0.2`, JUnit `6.1.3`, WebDriverManager `6.4.1` | Teams writing concise, readable Groovy UI tests directly with JUnit 6 |
| [`junit6-cucumber-webdrivermanager`](./junit6-cucumber-webdrivermanager) | BDD / Gherkin (Cucumber 8) | Tyro `1.8.0`, Groovy `6.0.2`, JUnit `6.1.3`, Cucumber `8.1.0`, WebDriverManager `6.4.1` | Teams practicing Behavior-Driven Development with `.feature` files |

---

## Prerequisites

- **JDK 17 or higher** (`java -version`)
- **Google Chrome** or **Mozilla Firefox** installed locally — *or* **Docker** when running with `CI=true`
- **No local Maven installation required**: each starter includes the Maven Wrapper (`./mvnw` / `mvnw.cmd`)

---

## Quick Start

1. **Clone this repository:**

   ```bash
   git clone https://github.com/Tyro-sc/tyro-starters.git
   cd tyro-starters
   ```

2. **Run a starter:**

   - **JUnit 6 starter:**
     ```bash
     cd junit6-webdrivermanager
     ./mvnw clean test
     ```

   - **JUnit 6 + Cucumber starter:**
     ```bash
     cd junit6-cucumber-webdrivermanager
     ./mvnw clean test
     ```

   > **Windows users:** Use `mvnw.cmd clean test` instead of `./mvnw clean test`.

By default, tests launch **Google Chrome** locally and run against [`https://tyro-sc.github.io/tyro-starters/`](https://tyro-sc.github.io/tyro-starters/).

---

## Browser & CI Configuration

Both starters read two optional environment variables to control browser selection and execution mode:

| Environment Variable | Values | Default | Description |
| :--- | :--- | :--- | :--- |
| `browser` | `chrome`, `firefox` | `chrome` | Selects which browser WebDriverManager launches |
| `CI` | `true`, `false` | `false` | When `true`, runs the browser inside Docker via `wdm.browserInDocker()` |

### Examples

```bash
# Run with Firefox locally
browser=firefox ./mvnw clean test

# Run with Chrome inside Docker (ideal for headless CI pipelines)
CI=true ./mvnw clean test

# Run with Firefox inside Docker
CI=true browser=firefox ./mvnw clean test
```

---

## What's Inside Each Starter

### 1. JUnit 6 + WebDriverManager (`junit6-webdrivermanager`)

```text
junit6-webdrivermanager/
├── pom.xml
├── mvnw / mvnw.cmd
└── src/test/groovy/sc/tyro/starter/junit6/
    ├── TyroExtension.groovy      # JUnit 6 BeforeAll/AfterAll lifecycle + WebBundle.init(webDriver)
    ├── ComponentFactory.groovy   # Example custom component factory ($('form') as Form)
    └── LoginPageTest.groovy      # Functional UI test using Tyro's Groovy DSL
```

- **`TyroExtension`** manages the `WebDriver` lifecycle once per test class and initializes Tyro via `WebBundle.init(webDriver)`.
- **`LoginPageTest`** demonstrates locating semantic components, interacting with them, and asserting their state:

```groovy
var email = field('Email')
var password = field('Password')
var languages = dropdown('Language')

fill email with 'my@email.org'
fill password with '123456'
on languages select 'FR'

email.should { have value('my@email.org') }
password.should { have value('123456') }
languages.should { have selectedItem('FR') }
```

### 2. JUnit 6 + Cucumber + WebDriverManager (`junit6-cucumber-webdrivermanager`)

```text
junit6-cucumber-webdrivermanager/
├── pom.xml
├── mvnw / mvnw.cmd
└── src/test/
    ├── groovy/sc/tyro/starter/junit6/
    │   ├── RunCucumberTest.groovy        # JUnit Platform @Suite entrypoint for Cucumber
    │   ├── ComponentFactory.groovy       # Example custom component factory
    │   └── steps/
    │       ├── Hooks.groovy              # @Before / @After scenario browser lifecycle
    │       └── StepDefinitions.groovy    # Gherkin step implementations using Tyro
    └── resources/
        ├── junit-platform.properties     # Disables Cucumber publish banner
        └── features/
            └── form.feature              # Sample Gherkin scenario
```

- **`RunCucumberTest`** runs all `.feature` files under `src/test/resources/features` using the JUnit Platform Cucumber engine.
- **`Hooks`** opens and closes a fresh browser session around each scenario.
- **`form.feature`** expresses the same workflow in Gherkin:

```gherkin
Feature: My Feature

  Scenario: Complete the form
    Given user visits our website
    When user gives 'my@email.org' as Email
    And user gives '1234' as Password
    And user chooses 'FR' as Language
    Then filled values are:
      | Email    | my@email.org |
      | Password | 1234         |
      | Language | FR           |
```

---

## Adapting a Starter for Your Project

1. **Copy** either `junit6-webdrivermanager` or `junit6-cucumber-webdrivermanager` into your own repository.
2. **Update `pom.xml`** with your project's `groupId`, `artifactId`, `version`, and `name`.
3. **Point to your application** by replacing `https://tyro-sc.github.io/tyro-starters/` in `LoginPageTest.groovy` or `StepDefinitions.groovy`.
4. **Customize Tyro** (e.g., wait timeout or custom component packages) inside `WebBundle.init(webDriver) { ... }` in `TyroExtension.groovy` or `Hooks.groovy`:

   ```groovy
   WebBundle.init(webDriver) {
       waitUntil = 5.seconds
       addPackages 'com.myapp.ui'
   }
   ```

---

## Resources

- **Tyro Documentation:** [https://docs.tyro.sc/](https://docs.tyro.sc/)
- **Tyro Source Code:** [https://github.com/Tyro-sc/tyro](https://github.com/Tyro-sc/tyro)
- **Sample Target Page:** [https://tyro-sc.github.io/tyro-starters/](https://tyro-sc.github.io/tyro-starters/)

## License

Tyro and its starter templates are licensed under the [Apache License 2.0](https://www.apache.org/licenses/LICENSE-2.0).
