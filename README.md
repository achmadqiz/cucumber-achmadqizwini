# SauceDemo Web – Cucumber BDD Selenium Automation

Proyek automation testing web untuk **SauceDemo** menggunakan Cucumber BDD, Selenium WebDriver, TestNG, Maven.

Package: `com.achmadqizwini.cucumber`

---

## SIT Document

You can view the System Integration Testing (SIT) Document here:
- [SIT Document - Google Spreadsheet](https://docs.google.com/spreadsheets/d/your-spreadsheet-id-here/edit) *(Please replace this placeholder with your actual Google Spreadsheet link)*

---

## Struktur Project (Best Practice)

```
selenium-cucumber-saucedemo/
├── pom.xml
└── src/test/
    ├── java/com/achmadqizwini/cucumber/
    │   ├── core/
    │   │   ├── ConfigReader.java          # Baca config.properties
    │   │   ├── DriverManager.java         # ThreadLocal WebDriver
    │   │   └── TestData.java              # Konstanta data test
    │   ├── exceptions/
    │   │   ├── ConfigurationException.java
    │   │   └── ElementNotInteractableException.java
    │   ├── hooks/
    │   │   └── Hooks.java                 # Cucumber @Before/@After
    │   ├── pages/
    │   │   ├── BasePage.java              # Helper Selenium + List<WebElement>
    │   │   ├── LoginPage.java             # Page: Login
    │   │   ├── InventoryPage.java         # Page: Products / Inventory
    │   │   ├── CartPage.java              # Page: Cart
    │   │   └── CheckoutPage.java          # Page: Checkout
    │   ├── stepdefinitions/
    │   │   ├── LoginSteps.java            # Step definitions: Login
    │   │   ├── InventorySteps.java        # Step definitions: Inventory
    │   │   ├── CartSteps.java             # Step definitions: Cart
    │   │   └── CheckoutSteps.java         # Step definitions: Checkout
    │   └── runners/
    │       └── TestRunner.java            # TestNG Cucumber Runner
    └── resources/
        ├── features/
        │   ├── login.feature              # Gherkin: Login scenarios
        │   ├── inventory.feature          # Gherkin: Inventory/Sort
        │   ├── cart.feature               # Gherkin: Cart management
        │   ├── checkout.feature           # Gherkin: Checkout flow
        │   └── e2e.feature                # Gherkin: End-to-end
        ├── config.properties
        ├── cucumber.properties
        ├── logback.xml
        └── test-data.properties
```

---

## Cucumber Best Practices yang Diterapkan

| Best Practice | Implementasi |
|-------------|------------|
| **Declarative Gherkin** | Scenarios fokus pada perilaku bisnis, bukan detail UI |
| **Background** | Login setup untuk scenarios yang membutuhkan autentikasi |
| **Scenario Outline** | Data-driven testing untuk login negative cases |
| **Tags** | `@smoke`, `@regression`, `@positive`, `@negative` |
| **PicoContainer DI** | State sharing antar step definitions tanpa static |
| **Page Object Model** | Pisahkan locator dari test logic |
| **Reusable Steps** | Step definitions dapat digunakan di banyak feature |
| **Fluent API** | Method chaining di Page Objects |
| **List<WebElement>** | Collection untuk manage multiple elements |
| **ThreadLocal WebDriver** | Aman untuk parallel execution |

---

## Prerequisites

| Requirement | Versi |
|---|---|
| Java JDK | 21+ |
| Maven | 3.9+ |
| Chrome/Firefox/Edge | Terbaru |

---

## Konfigurasi

Edit `src/test/resources/config.properties`:

```properties
browser=chrome
# Options: chrome, firefox, edge

headless=false
# Set true untuk CI/CD

browser.maximize=true
```

---

## Cara Menjalankan

```bash
# Semua test
mvn clean test

# Tag tertentu
mvn clean test -Dcucumber.filter.tags="@smoke"
mvn clean test -Dcucumber.filter.tags="@login"
mvn clean test -Dcucumber.filter.tags="@checkout"

# Headless mode
mvn clean test -Dheadless=true

# Browser tertentu
mvn clean test -Dbrowser=firefox
```

---

## Reporting

Cucumber menghasilkan report otomatis:
- **HTML Report**: `target/cucumber-reports/cucumber.html`
- **JSON Report**: `target/cucumber-reports/cucumber.json`
- **JUnit XML**: `target/cucumber-reports/cucumber.xml`
- **Timeline**: `target/cucumber-reports/timeline`

---

## Perubahan dari Project Appium

| Aspek | Appium (Lama) | Selenium Cucumber (Baru) |
|-------|---------------|--------------------------|
| Platform | Android Mobile | Web Browser |
| Test Framework | TestNG | Cucumber + TestNG |
| Driver | AndroidDriver | WebDriver (Chrome/Firefox/Edge) |
| DI | Manual | PicoContainer |
| Reporting | ExtentReports | Cucumber Native Reports |
| Locator | content-desc/xpath | id/css/data-test |
| Assertion | TestNG Assert | TestNG Assert (tetap) |
| Logging | SLF4J + Logback | SLF4J + Logback (tetap) |
