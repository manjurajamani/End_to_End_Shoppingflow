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
    Then Click Proceed to Checkout