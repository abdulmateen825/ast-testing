# Automated Software Testing Lab

This repository contains the Cucumber shopping-cart project, Cypress SauceDemo tests, and safe Part C configuration evidence.

## Part A - Cucumber shopping cart

```powershell
cd cart-cucumber-bdd
mvn clean test
mvn test "-Dcucumber.filter.tags=@smoke"
mvn test "-Dcucumber.filter.tags=@regression"
mvn test "-Dcucumber.filter.tags=@negative"
mvn test "-Dcucumber.filter.tags=not @negative"
```

The HTML and JSON reports are in `cart-cucumber-bdd/reports/`. Existing terminal evidence is in `cart-cucumber-bdd/screenshots/`.

## Part B - Cypress / SauceDemo

```powershell
cd saucedemo-cypress-bdd
npm install
npm run test:e2e
```

Use `npm run cy:open` to open Cypress interactively. The specs are in `cypress/e2e/`; a passing inventory screenshot is saved under `cypress/screenshots/`.

## Part C - DVWA

The sanitized report in `part-c/DVWA_Lab_Report_Sanitized.docx` answers the conceptual questions and includes the supplied screenshots with sensitive input/result panels redacted. The original unredacted report remains excluded. Use DVWA only in an isolated, authorized lab, and do not publish payloads, extracted account data, hashes, or cracking results.
