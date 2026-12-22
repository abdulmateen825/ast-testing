# Cart Cucumber BDD Assignment

## Setup
- Java 17+
- Maven

## Running all tests
mvn clean test

## Running tagged subsets
mvn test "-Dcucumber.filter.tags=@smoke"
mvn test "-Dcucumber.filter.tags=not @negative"

## Reports
HTML and JSON reports are generated at target/cucumber-reports/
and copied into /reports for submission.

## Screenshots
See /screenshots for proof of all scenarios passing and a tag-filtered run.