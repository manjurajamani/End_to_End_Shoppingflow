# Lesson 24 – Full E-Commerce Flow

**Done = an end-to-end shopping flow automated with Cucumber BDD on Amazon: open the store, search, sort, open the first product, add it to the cart and check the cart.**

## The flow (Gherkin scenario)
```gherkin
Feature: Amazon Shopping Flow

  Scenario: Enter the Amazon Website
    Given Open the Browser
    When Enter the link "https://www.amazon.ca"
    Then GIve te input as "Laptop" in searchbar
    And Click Search
    And Click the Sort by dropdown
    And Click the first laptop
    And Click Add to Cart
    Then I should see the laptop in the cart

Files

EndtoEndTest.feature — the Gherkin scenario (Given/When/Then/And)
EndtoEndTest.java — step definitions (package End_to_End_ShoppingFlow.Stepdefinition)
TestRunner.java — Cucumber runner (package Runners)
pom.xml — Maven dependencies (Selenium, TestNG, Cucumber)
Site: Amazon Canada – https://www.amazon.ca

How to run

Right-click TestRunner.java → Run.
Chrome opens Amazon, searches "Laptop", sorts by price, opens the first laptop, adds it to the cart and checks the cart.
The console shows each Gherkin step passing.

What I learned

The same end-to-end flow can be written in plain English (Gherkin) and connected to Java step definitions.
Step text in Java must match the feature lines exactly — and Gherkin keywords take no colon (Given Open the Browser, not Given :).
Amazon sometimes shows a "Continue shopping" bot-check page first — a try/catch click handles it, and the wait needs to be long enough (10 seconds) for Amazon to load.
Amazon's Sort by is a custom dropdown (not a <select>) — click it, then click the option by its ID (s-result-sort-select_1 = Price: Low to High).
A footer popup can cover the search results — scrollIntoView + JavaScript click gets past it.
The Add to Cart button sits lower on the product page — scroll to it first (scrollIntoView), then click.
Proceed to Checkout (proceedToRetailCheckout) takes you to the Amazon sign-in page — a full checkout needs an Amazon account, so the automated flow stops there.

Two small notes on your code: if `add-to-cart-button-ubb` times out, change it back to `add-to-cart-button`. And your checkout step will open Amazon's sign-in page — that's expected, since checkout needs an account.
