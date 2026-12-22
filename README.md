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

Only the supplied High-security configuration screenshot is included under `part-c/evidence/`. The local DVWA report is excluded because it contains operational input/result details. Use DVWA only in an isolated, authorized lab, and do not publish payloads, extracted account data, hashes, or cracking results.
