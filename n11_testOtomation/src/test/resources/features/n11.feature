Feature: Complete purchase flow

  Scenario: Login, search, add to cart, checkout
    Given I am on the n11 homepage
    When I navigate to login page
    And I login with valid credentials
    When I search for "bilgisayar"
    And I select the first product in results
    And I add it to cart
    Then the cart should contain at least 1 item
    When I go to the cart
    Then I should see items in the cart
    When I proceed to checkout
    Then I should reach "checkout page"
    Then I should reach "login/checkout step"
