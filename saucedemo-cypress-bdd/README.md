# SauceDemo Cypress end-to-end assignment

This project contains Cypress end-to-end tests for login, navigation, checkout, assertions, aliases, and a reusable login command on the public SauceDemo demo app.

## Requirements and setup

Install Node.js and npm, then open a terminal in this project directory and install the project dependencies:

```sh
npm install
```

## Run Cypress

Open the interactive Cypress runner:

```sh
npx cypress open
```

Run all specs headlessly:

```sh
npx cypress run
```

You can also use `npm run cy:open` or `npm run test:e2e`.

Run a specific spec:

```sh
npx cypress run --spec "cypress/e2e/login.cy.js"
npx cypress run --spec "cypress/e2e/navigation.cy.js"
npx cypress run --spec "cypress/e2e/assertions.cy.js"
```

## Part B coverage

Task 1 is covered by `login.cy.js` (valid login and two login errors) and `navigation.cy.js` (menu navigation, product-page navigation, and checkout form submission). Task 2 is kept in the separate `assertions.cy.js` spec and covers visibility, exact text, an image `alt` attribute, a negative assertion, cart-link alias reuse, a reusable `cy.login()` custom command, and a `beforeEach()` visit. The custom command is defined in `cypress/support/commands.js` and loaded from `cypress/support/e2e.js`.

For the required passing-test evidence, run `npm run test:e2e` and capture the terminal or Cypress runner showing all specs passing. Save that screenshot with the project when submitting.

The valid-login test also saves a page screenshot at `cypress/screenshots/login.cy.js/task-1-valid-login-inventory.png` when it passes. Cypress saves test screenshots under `cypress/screenshots/`.

## Reflection

The trickiest issue was that SauceDemo's cart control does not expose an `href` attribute. The original test expected one, so it failed even though clicking the cart worked. I changed that test to verify the actual result of the click: navigation to the cart page. I used a product image's `alt` attribute for the separate attribute assertion instead. This made the assertions match the app's real behavior while keeping the tests focused on different page elements.

## Project layout

```text
cypress.config.js
cypress/
  e2e/
    assertions.cy.js
    login.cy.js
    navigation.cy.js
  support/
    commands.js
    e2e.js
package.json
```

The Cypress base URL is configured as `https://www.saucedemo.com`; specs use relative paths. The custom `cy.login(username, password)` command lives in `cypress/support/commands.js` and is loaded by `cypress/support/e2e.js`.
